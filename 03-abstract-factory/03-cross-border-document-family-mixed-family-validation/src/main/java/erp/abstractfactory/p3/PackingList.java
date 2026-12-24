package erp.abstractfactory.p3;

/** 装箱单产品。 */
public interface PackingList {
    String country();

    String render(OrderInfo o);
}
