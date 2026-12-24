package erp.mediator.p1;

import java.math.BigDecimal;

/** 订单录入界面联动验收演示。 */
public class Demo {
    public static void main(String[] args) {
        OrderFormMediator mediator = new OrderFormMediator();
        CustomerPanel customer = new CustomerPanel(mediator);
        PricePanel price = new PricePanel(mediator);
        StockPanel stock = new StockPanel(mediator);
        CreditPanel credit = new CreditPanel(mediator);
        mediator.bind(customer, price, stock, credit);

        customer.selectCustomer("华东机械", "VIP");
        check(price.getPrice().compareTo(new BigDecimal("90.00")) == 0,
                "VIP 价格应为 90.00，实际=" + price.getPrice());
        check(stock.getReserved() == 10, "选客户后库存应预占 10 件，实际=" + stock.getReserved());
        check(credit.getLastCheckedAmount() != null, "选客户后应执行额度检查");
        check(price.getApplyCount() == 1, "选客户后价格只应计算一次");
        check(mediator.getDispatchCount() == 1,
                "一次客户变化只应分发一次，实际=" + mediator.getDispatchCount());
        System.out.println("选客户完成: 客户=" + customer.getCustomer()
                + ", 等级=" + customer.getPriceLevel()
                + ", 价格=" + price.getPrice()
                + ", 预占=" + stock.getReserved()
                + ", 额度检查=" + credit.getLastCheckedAmount()
                + ", 分发次数=" + mediator.getDispatchCount()
                + ", 重入抑制=" + mediator.getSuppressedCount());

        // 改数量：只触发库存与额度，不重复算价
        int priceApplyBefore = price.getApplyCount();
        int creditCheckBefore = credit.getCheckCount();
        int reservedBefore = stock.getReserved();
        mediator.changeQty(5);
        check(stock.getReserved() == reservedBefore + 5, "改数量后应多预占 5 件");
        check(price.getApplyCount() == priceApplyBefore, "changeQty 不应重新计算价格");
        check(credit.getCheckCount() == creditCheckBefore + 1, "changeQty 应触发一次额度检查");
        check(mediator.getDispatchCount() == 2,
                "联动次数应有限且为 2，实际=" + mediator.getDispatchCount());
        System.out.println("改数量完成: 预占=" + stock.getReserved()
                + ", 价格重算次数=" + price.getApplyCount()
                + ", 额度检查次数=" + credit.getCheckCount()
                + ", 分发次数=" + mediator.getDispatchCount()
                + ", 重入抑制=" + mediator.getSuppressedCount());

        // 超额提示分支
        credit.check(new BigDecimal("12000.00"));
        check(credit.getLastCheckedAmount().compareTo(new BigDecimal("12000.00")) == 0,
                "超额检查应被记录");

        // 非法输入
        try {
            customer.selectCustomer("", "VIP");
            throw new AssertionError("空客户应被拒绝");
        } catch (IllegalArgumentException expected) {
            // 预期
        }
        try {
            new CustomerPanel(null);
            throw new AssertionError("null 中介者应被拒绝");
        } catch (IllegalArgumentException expected) {
            // 预期
        }
        try {
            stock.reserve(0);
            throw new AssertionError("0 预占应被拒绝");
        } catch (IllegalArgumentException expected) {
            // 预期
        }
        System.out.println("[PASS] 17-1 订单录入界面联动全部验收项通过");
    }

    private static void check(boolean condition, String message) {
        if (!condition) {
            throw new AssertionError(message);
        }
    }
}
