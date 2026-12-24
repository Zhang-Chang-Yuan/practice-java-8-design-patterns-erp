package erp.abstractfactory.p3;

/** 报关单产品。 */
public interface CustomsForm {
    String country();

    String render(OrderInfo o);
}
