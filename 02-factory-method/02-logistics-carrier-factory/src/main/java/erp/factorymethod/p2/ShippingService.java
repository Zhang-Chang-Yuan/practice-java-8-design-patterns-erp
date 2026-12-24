package erp.factorymethod.p2;

/**
 * 统一承运商服务接口。
 */
public interface ShippingService {
    /** 承运商编码，如 SF / JD。 */
    String carrierCode();

    /** 创建面单并返回面单号。 */
    String createWaybill(Shipment s);

    /** 查询物流轨迹摘要。 */
    String queryTrace(String waybillNo);

    /** 取消面单。 */
    void cancel(String waybillNo);
}
