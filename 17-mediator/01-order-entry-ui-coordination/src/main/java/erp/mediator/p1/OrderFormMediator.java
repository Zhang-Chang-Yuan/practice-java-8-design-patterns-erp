package erp.mediator.p1;

import java.math.BigDecimal;

/** 订单表单中介者：集中按事件分发联动，updating 防止循环触发。 */
public class OrderFormMediator implements OrderMediator {
    private CustomerPanel customer;
    private PricePanel price;
    private StockPanel stock;
    private CreditPanel credit;
    private boolean updating;
    private int dispatchCount;
    private int suppressedCount;

    public void bind(CustomerPanel c, PricePanel p, StockPanel s, CreditPanel cr) {
        if (c == null || p == null || s == null || cr == null) {
            throw new IllegalArgumentException("四个同事模块都不能为空");
        }
        this.customer = c;
        this.price = p;
        this.stock = s;
        this.credit = cr;
    }

    public void notify(Colleague sender, String event, Object data) {
        if (event == null || event.trim().isEmpty()) {
            throw new IllegalArgumentException("event 不能为空");
        }
        if (updating) {
            suppressedCount++;
            return;
        }
        ensureBound();
        updating = true;
        try {
            dispatchCount++;
            if ("CUSTOMER_CHANGED".equals(event)) {
                // 客户变化：带出价格等级、预占 10 件、检查信用额度
                price.applyLevel(customer.getPriceLevel());
                stock.reserve(10);
                credit.check(price.getPrice().multiply(BigDecimal.TEN));
            } else if ("PRICE_CHANGED".equals(event)) {
                credit.check(price.getPrice());
            } else if ("STOCK_CHANGED".equals(event)) {
                BigDecimal qty = BigDecimal.valueOf(stock.getReserved());
                credit.check(price.getPrice().multiply(qty));
            }
            // 未知事件忽略，避免把联动错误扩散
        } finally {
            updating = false;
        }
    }

    /** 模拟用户修改数量：只触发库存预占与额度检查，不重新算价。 */
    public void changeQty(int qty) {
        if (qty <= 0) {
            throw new IllegalArgumentException("qty 必须大于 0");
        }
        ensureBound();
        if (updating) {
            return;
        }
        updating = true;
        try {
            dispatchCount++;
            stock.reserve(qty);
            credit.check(price.getPrice().multiply(BigDecimal.valueOf(qty)));
        } finally {
            updating = false;
        }
    }

    private void ensureBound() {
        if (customer == null || price == null || stock == null || credit == null) {
            throw new IllegalStateException("OrderFormMediator 尚未绑定全部模块");
        }
    }

    public int getDispatchCount() { return dispatchCount; }
    public int getSuppressedCount() { return suppressedCount; }
}
