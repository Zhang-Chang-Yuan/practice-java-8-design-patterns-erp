package erp.iterator.p1;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;

/** 订单集合分页迭代器验收演示。 */
public class Demo {
    public static void main(String[] args) {
        OrderRepository repository = new OrderRepository();
        for (int i = 1; i <= 250; i++) {
            repository.add(new Order("SO" + (i < 10 ? "00" : i < 100 ? "0" : "") + i,
                    "客户" + i, new BigDecimal("100.00")));
        }
        check(repository.size() == 250, "应装入 250 条订单");

        PageIterator iterator = repository.iterator(100);
        List<Integer> pageSizes = new ArrayList<Integer>();
        while (iterator.hasNext()) {
            List<Order> page = iterator.next();
            pageSizes.add(Integer.valueOf(page.size()));
            check(!page.isEmpty(), "最后一页也不应返回空列表");
            System.out.println("第 " + iterator.currentPage() + " 页: 数量=" + page.size()
                    + ", 首=" + page.get(0).getOrderNo()
                    + ", 尾=" + page.get(page.size() - 1).getOrderNo());
            try {
                page.add(new Order("HACK", "x", BigDecimal.ONE));
                throw new AssertionError("分页应返回不可修改列表");
            } catch (UnsupportedOperationException expected) {
                // 预期
            }
        }
        check(pageSizes.toString().equals("[100, 100, 50]"),
                "250 条按 100 分页数量应为 100/100/50，实际=" + pageSizes);
        check(iterator.totalPages() == 3, "totalPages 应为 3");
        check(!iterator.hasNext(), "遍历完成后 hasNext 应为 false");

        // hasNext 无副作用：连续调用不会跳页
        PageIterator noSideEffect = repository.iterator(100);
        check(noSideEffect.hasNext() && noSideEffect.hasNext() && noSideEffect.hasNext(),
                "hasNext 连续调用应保持 true");
        check(noSideEffect.next().size() == 100, "连续 hasNext 后第一页仍应为 100 条");

        // remove 不支持
        try {
            noSideEffect.remove();
            throw new AssertionError("remove 应抛 UnsupportedOperationException");
        } catch (UnsupportedOperationException expected) {
            // 预期
        }

        // 非法 pageSize
        try {
            repository.iterator(0);
            throw new AssertionError("pageSize=0 应抛 IllegalArgumentException");
        } catch (IllegalArgumentException expected) {
            check(expected.getMessage().contains("pageSize"), "异常应说明 pageSize");
        }
        try {
            repository.iterator(-5);
            throw new AssertionError("负数 pageSize 应抛 IllegalArgumentException");
        } catch (IllegalArgumentException expected) {
            // 预期
        }

        // 空仓储：hasNext 立即 false；next 抛 NoSuchElementException
        OrderRepository empty = new OrderRepository();
        PageIterator emptyIt = empty.iterator(10);
        check(!emptyIt.hasNext(), "空仓储 hasNext 应为 false");
        check(emptyIt.totalPages() == 0, "空仓储总页数应为 0");
        try {
            emptyIt.next();
            throw new AssertionError("空迭代器 next 应抛 NoSuchElementException");
        } catch (NoSuchElementException expected) {
            // 预期
        }
        System.out.println("[PASS] 16-1 订单集合分页迭代器全部验收项通过");
    }

    private static void check(boolean condition, String message) {
        if (!condition) {
            throw new AssertionError(message);
        }
    }
}
