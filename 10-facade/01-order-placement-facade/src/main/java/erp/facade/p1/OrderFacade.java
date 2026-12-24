package erp.facade.p1;

import java.math.BigDecimal;
import java.math.RoundingMode;

/**
 * 下单门面：负责子系统编排、库存补偿和异常翻译，不计算优惠规则。
 */
public class OrderFacade {
    private final ProductService product;
    private final StockService stock;
    private final PromotionService promotion;
    private final OrderRepository repository;

    public OrderFacade() {
        this(new ProductService(), new StockService(), new PromotionService(), new OrderRepository());
    }

    /** 供 Demo 构造确定性失败/成功的落单环境，不暴露子系统给业务调用方。 */
    OrderFacade(double repositoryFailRate) {
        this(new ProductService(), new StockService(), new PromotionService(),
                new OrderRepository(repositoryFailRate));
    }

    public OrderFacade(ProductService p, StockService s, PromotionService pr, OrderRepository r) {
        if (p == null || s == null || pr == null || r == null) {
            throw new IllegalArgumentException("子系统依赖不能为空");
        }
        this.product = p;
        this.stock = s;
        this.promotion = pr;
        this.repository = r;
    }

    /**
     * 编排：查价 -> 锁库存 -> 算优惠 -> 落单。
     * 锁库存不足直接返回失败；后续步骤失败则释放已锁库存并抛 PlaceOrderException。
     */
    public PlaceOrderResult placeOrder(PlaceOrderCommand cmd) {
        validateCommand(cmd);
        BigDecimal unitPrice;
        try {
            unitPrice = product.priceOf(cmd.getItemCode());
        } catch (RuntimeException e) {
            throw new PlaceOrderException("商品查询失败: " + e.getMessage(), e);
        }

        BigDecimal amount = unitPrice.multiply(BigDecimal.valueOf(cmd.getQty()))
                .setScale(2, RoundingMode.HALF_UP);

        try {
            stock.lock(cmd.getItemCode(), cmd.getWarehouse(), cmd.getQty());
        } catch (IllegalStateException e) {
            // 库存不足是业务失败，直接返回失败结果，不生成订单
            return PlaceOrderResult.fail("库存锁定失败: " + e.getMessage());
        } catch (RuntimeException e) {
            throw new PlaceOrderException("锁库存异常: " + e.getMessage(), e);
        }

        boolean locked = true;
        try {
            BigDecimal payAmount = promotion.discount(amount, cmd.getCouponCode());
            String orderNo = repository.save(cmd.getCustomer(), cmd.getItemCode(),
                    cmd.getQty(), payAmount);
            locked = false;
            return PlaceOrderResult.ok(orderNo, payAmount);
        } catch (RuntimeException e) {
            if (locked) {
                try {
                    stock.release(cmd.getItemCode(), cmd.getWarehouse(), cmd.getQty());
                } catch (RuntimeException releaseError) {
                    e.addSuppressed(releaseError);
                }
            }
            if (e instanceof PlaceOrderException) {
                throw (PlaceOrderException) e;
            }
            throw new PlaceOrderException("下单失败，库存已释放: " + e.getMessage(), e);
        }
    }

    /** 供上层只读查询库存的简化入口，避免 Controller 直接依赖库存子系统。 */
    public int availableStock(String itemCode, String wh) {
        return stock.available(itemCode, wh);
    }

    public int orderCount() {
        return repository.savedCount();
    }

    private static void validateCommand(PlaceOrderCommand cmd) {
        if (cmd == null) {
            throw new PlaceOrderException("下单命令不能为空");
        }
        if (cmd.getCustomer() == null || cmd.getCustomer().trim().isEmpty()) {
            throw new PlaceOrderException("客户不能为空");
        }
        if (cmd.getItemCode() == null || cmd.getItemCode().trim().isEmpty()) {
            throw new PlaceOrderException("商品编码不能为空");
        }
        if (cmd.getWarehouse() == null || cmd.getWarehouse().trim().isEmpty()) {
            throw new PlaceOrderException("仓库不能为空");
        }
        if (cmd.getQty() <= 0) {
            throw new PlaceOrderException("购买数量必须大于 0");
        }
    }
}
