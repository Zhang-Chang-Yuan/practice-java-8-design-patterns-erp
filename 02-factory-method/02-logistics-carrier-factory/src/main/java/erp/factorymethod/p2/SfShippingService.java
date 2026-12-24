package erp.factorymethod.p2;

import java.math.BigDecimal;

/**
 * 顺丰实现（模拟）。服务本身无状态，工厂每次 create 返回新实例不会互相污染。
 */
public class SfShippingService implements ShippingService {
    private static final String CODE = "SF";
    private static final BigDecimal MAX_WEIGHT_KG = new BigDecimal("20");

    public String carrierCode() {
        return CODE;
    }

    public String createWaybill(Shipment s) {
        if (s == null) {
            throw new IllegalArgumentException("运单数据不能为空");
        }
        if (s.getWeightKg().compareTo(MAX_WEIGHT_KG) > 0) {
            throw new IllegalArgumentException("顺丰面单重量超限（上限 20kg），单号="
                    + s.getOrderNo() + "，实际重量=" + s.getWeightKg() + "kg");
        }
        return CODE + "-" + s.getOrderNo();
    }

    public String queryTrace(String waybillNo) {
        requirePrefix(waybillNo);
        return "顺丰轨迹[" + waybillNo + "]: 已揽收 -> 运输中";
    }

    public void cancel(String waybillNo) {
        requirePrefix(waybillNo);
    }

    private static void requirePrefix(String waybillNo) {
        if (waybillNo == null || !waybillNo.startsWith(CODE + "-")) {
            throw new IllegalArgumentException("顺丰面单号格式非法: " + waybillNo);
        }
    }
}
