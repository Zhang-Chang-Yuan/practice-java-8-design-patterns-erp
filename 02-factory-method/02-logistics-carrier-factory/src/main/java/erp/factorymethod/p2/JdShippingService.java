package erp.factorymethod.p2;

/**
 * 京东物流实现（模拟）。
 */
public class JdShippingService implements ShippingService {
    private static final String CODE = "JD";

    public String carrierCode() {
        return CODE;
    }

    public String createWaybill(Shipment s) {
        if (s == null) {
            throw new IllegalArgumentException("运单数据不能为空");
        }
        return CODE + "-" + s.getOrderNo();
    }

    public String queryTrace(String waybillNo) {
        requirePrefix(waybillNo);
        return "京东轨迹[" + waybillNo + "]: 已出库 -> 派送中";
    }

    public void cancel(String waybillNo) {
        requirePrefix(waybillNo);
    }

    private static void requirePrefix(String waybillNo) {
        if (waybillNo == null || !waybillNo.startsWith(CODE + "-")) {
            throw new IllegalArgumentException("京东面单号格式非法: " + waybillNo);
        }
    }
}
