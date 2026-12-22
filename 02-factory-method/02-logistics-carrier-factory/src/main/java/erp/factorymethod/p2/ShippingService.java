package erp.factorymethod.p2;

/**
 * 统一承运商服务
 */
public interface ShippingService {
    /** TODO: 承运商编码，如 SF */
    String carrierCode();

    /** TODO: 创建面单，返回面单号 */
    String createWaybill(Shipment s);

    /** TODO: 查询物流轨迹摘要 */
    String queryTrace(String waybillNo);

    /** TODO: 取消面单 */
    void cancel(String waybillNo);
}
