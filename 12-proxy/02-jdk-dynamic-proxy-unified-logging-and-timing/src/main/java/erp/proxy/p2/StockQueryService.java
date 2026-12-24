package erp.proxy.p2;

/** 第二个被代理接口，用于验证同一个 InvocationHandler 的通用性。 */
public interface StockQueryService {
    int queryStock(String item);
}
