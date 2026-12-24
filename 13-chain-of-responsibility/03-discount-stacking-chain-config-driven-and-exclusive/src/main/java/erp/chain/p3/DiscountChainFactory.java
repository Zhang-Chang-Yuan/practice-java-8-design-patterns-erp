package erp.chain.p3;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.UncheckedIOException;
import java.math.BigDecimal;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/** 折扣链工厂：从 discount-rules.csv 读取规则顺序并动态组装责任链。 */
public class DiscountChainFactory {
    private final Path file;

    public DiscountChainFactory() {
        this(Paths.get("data/discount-rules.csv"));
    }

    public DiscountChainFactory(Path file) {
        if (file == null) {
            throw new IllegalArgumentException("file 不能为空");
        }
        this.file = file;
    }

    public DiscountHandler build(String configKey) {
        List<String> rules = rulesOf(configKey);
        DiscountHandler head = null;
        DiscountHandler tail = null;
        for (String rule : rules) {
            DiscountHandler handler = createHandler(rule, configKey);
            if (head == null) {
                head = handler;
                tail = handler;
            } else {
                tail.setNext(handler);
                tail = handler;
            }
        }
        return head;
    }

    public List<String> rulesOf(String configKey) {
        if (configKey == null || configKey.trim().isEmpty()) {
            throw new IllegalArgumentException("configKey 不能为空");
        }
        String key = configKey.trim();
        TreeMap<Integer, String> ordered = new TreeMap<Integer, String>();
        int lineNo = 0;
        try (BufferedReader reader = Files.newBufferedReader(file, StandardCharsets.UTF_8)) {
            String line;
            while ((line = reader.readLine()) != null) {
                lineNo++;
                if (lineNo == 1 && line.startsWith("\uFEFF")) {
                    line = line.substring(1);
                }
                String trimmed = line.trim();
                if (trimmed.isEmpty() || trimmed.startsWith("#")) {
                    continue;
                }
                String[] cols = trimmed.split(",", -1);
                if (cols.length < 3) {
                    throw new IllegalArgumentException("discount-rules.csv 第 " + lineNo
                            + " 行格式非法: " + line);
                }
                if ("configKey".equalsIgnoreCase(cols[0].trim())) {
                    continue;
                }
                if (!key.equals(cols[0].trim())) {
                    continue;
                }
                int order;
                try {
                    order = Integer.parseInt(cols[1].trim());
                } catch (NumberFormatException e) {
                    throw new IllegalArgumentException("discount-rules.csv 第 " + lineNo
                            + " 行 order 不是整数: " + cols[1], e);
                }
                ordered.put(Integer.valueOf(order), cols[2].trim());
            }
        } catch (IOException e) {
            throw new UncheckedIOException("读取折扣规则失败: " + file, e);
        }
        if (ordered.isEmpty()) {
            throw new IllegalArgumentException("找不到折扣配置: " + configKey);
        }
        return Collections.unmodifiableList(new ArrayList<String>(ordered.values()));
    }

    private DiscountHandler createHandler(String rule, String configKey) {
        if ("MEMBER".equals(rule)) {
            return new MemberHandler("V1");
        }
        if ("CATEGORY".equals(rule)) {
            return new CategoryHandler();
        }
        if ("COUPON".equals(rule)) {
            return new CouponHandler(new BigDecimal("50.00"));
        }
        if ("FULL_CUT".equals(rule)) {
            return new FullCutHandler();
        }
        throw new IllegalArgumentException("未知折扣规则: " + rule
                + "，配置=" + configKey);
    }
}
