package erp.factorymethod.p2;

/**
 * 京东实现（模拟）
 */
public class JdShippingService implements ShippingService {
    public String carrierCode() {
        // TODO: 返回 JD
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public String createWaybill(Shipment s) {
        // TODO: 返回 JD-<orderNo>
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public String queryTrace(String waybillNo) {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public void cancel(String waybillNo) {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }
}
