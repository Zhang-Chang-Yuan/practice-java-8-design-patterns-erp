package erp.facade.p1;

/**
 * 下单门面
 */
public class OrderFacade {
    private final ProductService product;
    private final StockService stock;
    private final PromotionService promotion;
    private final OrderRepository repository;

    public OrderFacade(ProductService p, StockService s, PromotionService pr, OrderRepository r) {
        // TODO: 注入子系统
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public PlaceOrderResult placeOrder(PlaceOrderCommand cmd) {
        // TODO: 编排：查价→锁库存→算优惠→落单→(失败则释放库存)；异常统一包成 PlaceOrderException
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }
}
