package erp.abstractfactory.p3;

/**
 * 报关单
 */
public interface CustomsForm {
    /** TODO: 国家标识 */
    String country();

    /** TODO: 渲染 */
    String render(OrderInfo o);
}
