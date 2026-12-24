package erp.factorymethod.p2;

import java.io.BufferedReader;
import java.math.BigDecimal;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Set;

/**
 * 物流承运商对接工厂验收演示。
 */
public class Demo {
    public static void main(String[] args) throws Exception {
        List<String[]> lines = readCsv(Paths.get("data/shipments.csv"));
        check(lines.size() == 4, "shipments.csv 应为表头 + 3 条数据");

        int success = 0;
        int unsupported = 0;
        for (int i = 1; i < lines.size(); i++) {
            String[] cols = lines.get(i);
            check(cols.length >= 5, "第 " + (i + 1) + " 行列数不足");
            Shipment shipment = new Shipment(cols[0].trim(), cols[2].trim(), cols[3].trim(),
                    new BigDecimal(cols[4].trim()));
            String carrier = cols[1].trim();
            try {
                ShippingService service = ShippingServiceFactory.create(carrier);
                String waybillNo = service.createWaybill(shipment);
                String trace = service.queryTrace(waybillNo);
                service.cancel(waybillNo);
                success++;
                System.out.println("[OK] " + shipment.getOrderNo() + " [" + carrier + "] -> "
                        + waybillNo + " | " + trace);
            } catch (IllegalArgumentException e) {
                unsupported++;
                System.out.println("[WARN] " + shipment.getOrderNo() + " 承运商 " + carrier
                        + " 未处理，Demo 继续运行: " + e.getMessage());
            }
        }
        check(success == 2 && unsupported == 1, "应成功处理 SF/JD 各一条，YTO 抛异常后继续");

        testRegistrationAndFreshInstances();
        testWeightLimit();
        testSupportedOrder();
        System.out.println("[PASS] 02-2 物流承运商对接工厂全部验收项通过");
    }

    private static void testRegistrationAndFreshInstances() {
        ShippingServiceFactory.register("DBL", DepponShippingService::new);
        ShippingService first = ShippingServiceFactory.create("dbl");
        ShippingService second = ShippingServiceFactory.create("DBL");
        check(first != second, "同一编码 create 两次应返回不同实例（服务无状态）");
        check("DBL".equals(first.carrierCode()), "DBL 实现应返回正确编码");
        Shipment shipment = new Shipment("SO20261221009", "赵六", "测试地址", new BigDecimal("2.5"));
        check("DBL-SO20261221009".equals(first.createWaybill(shipment)), "DBL 面单号格式");
        System.out.println("[PASS] 注册新承运商 DBL 后可用，且每次 create 返回新实例");
    }

    private static void testWeightLimit() {
        Shipment heavy = new Shipment("SO20261221099", "王五", "测试地址", new BigDecimal("20.5"));
        try {
            new SfShippingService().createWaybill(heavy);
            throw new AssertionError("顺丰重量超限应抛 IllegalArgumentException");
        } catch (IllegalArgumentException expected) {
            check(expected.getMessage().contains("SO20261221099"),
                    "重量超限异常信息必须包含单号");
        }
        Shipment exactly20 = new Shipment("SO20261221100", "王五", "测试地址", new BigDecimal("20.0"));
        check("SF-SO20261221100".equals(new SfShippingService().createWaybill(exactly20)),
                "20kg 恰好等于上限应允许创建");

        try {
            ShippingServiceFactory.create("YTO");
            throw new AssertionError("未注册编码应抛异常");
        } catch (IllegalArgumentException expected) {
            check(expected.getMessage().contains("SF") && expected.getMessage().contains("JD"),
                    "未知编码异常应列出已支持编码");
        }
        System.out.println("[PASS] 重量超限异常信息含单号；未知编码列出支持列表");
    }

    private static void testSupportedOrder() {
        Set<String> supported = ShippingServiceFactory.supported();
        List<String> order = new ArrayList<String>(supported);
        check(order.equals(Arrays.asList("SF", "JD", "DBL")), "supported() 顺序应为注册顺序");
        try {
            supported.add("HACK");
            throw new AssertionError("supported() 应返回只读集合");
        } catch (UnsupportedOperationException expected) {
            // 预期
        }
        System.out.println("[PASS] supported() 保持注册顺序且只读: " + order);
    }

    private static List<String[]> readCsv(Path file) throws Exception {
        List<String[]> result = new ArrayList<String[]>();
        try (BufferedReader reader = Files.newBufferedReader(file, StandardCharsets.UTF_8)) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.startsWith("\uFEFF")) {
                    line = line.substring(1);
                }
                if (line.trim().isEmpty()) {
                    continue;
                }
                result.add(line.split(",", -1));
            }
        }
        return result;
    }

    private static void check(boolean condition, String message) {
        if (!condition) {
            throw new AssertionError(message);
        }
    }
}
