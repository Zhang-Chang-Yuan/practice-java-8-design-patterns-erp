package erp.abstractfactory.p3;

/**
 * 商业发票
 */
public interface Invoice {
    /** TODO: 国家标识 */
    String country();

    /** TODO: 渲染 */
    String render(OrderInfo o);
}
