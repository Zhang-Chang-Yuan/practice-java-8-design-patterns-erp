package erp.factorymethod.p2;

/**
 * 德邦实现示例：新增承运商只需增加本类并在工厂注册，无需改工厂代码。
 */
public class DepponShippingService implements ShippingService {
    private static final String CODE = "DBL";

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
        if (waybillNo == null || !waybillNo.startsWith(CODE + "-")) {
            throw new IllegalArgumentException("德邦面单号格式非法: " + waybillNo);
        }
        return "德邦轨迹[" + waybillNo + "]: 已揽收 -> 运输中";
    }

    public void cancel(String waybillNo) {
        if (waybillNo == null || !waybillNo.startsWith(CODE + "-")) {
            throw new IllegalArgumentException("德邦面单号格式非法: " + waybillNo);
        }
    }
}
