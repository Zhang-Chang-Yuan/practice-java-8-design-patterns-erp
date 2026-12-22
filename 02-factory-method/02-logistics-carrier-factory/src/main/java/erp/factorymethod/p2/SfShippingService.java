package erp.factorymethod.p2;

/**
 * 顺丰实现（模拟）
 */
public class SfShippingService implements ShippingService {
    public String carrierCode() {
        // TODO: 返回 SF
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public String createWaybill(Shipment s) {
        // TODO: 返回 SF-<orderNo>，重量超过 20kg 抛 IllegalArgumentException
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public String queryTrace(String waybillNo) {
        // TODO: 返回固定轨迹文本
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public void cancel(String waybillNo) {
        // TODO: 面单号不以 SF- 开头则抛异常
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }
}
