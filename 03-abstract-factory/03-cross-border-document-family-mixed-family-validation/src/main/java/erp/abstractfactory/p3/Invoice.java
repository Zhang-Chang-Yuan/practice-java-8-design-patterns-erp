package erp.abstractfactory.p3;

/** 商业发票产品。 */
public interface Invoice {
    String country();

    String render(OrderInfo o);
}
