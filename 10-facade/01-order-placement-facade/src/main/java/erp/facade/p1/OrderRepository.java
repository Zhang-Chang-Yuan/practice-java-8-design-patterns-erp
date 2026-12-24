package erp.facade.p1;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.concurrent.ThreadLocalRandom;
import java.util.concurrent.atomic.AtomicInteger;

/** 订单存储（子系统），可配置落单失败概率用于演示补偿。 */
public class OrderRepository {
    private final double failRate;
    private final AtomicInteger sequence = new AtomicInteger();
    private final AtomicInteger savedCount = new AtomicInteger();

    public OrderRepository() {
        this(0.05);
    }

    public OrderRepository(double failRate) {
        if (failRate < 0 || failRate > 1 || Double.isNaN(failRate)) {
            throw new IllegalArgumentException("failRate 必须在 [0,1] 内");
        }
        this.failRate = failRate;
    }

    public String save(String customer, String item, int qty, BigDecimal amount) {
        if (customer == null || customer.trim().isEmpty()) {
            throw new IllegalArgumentException("customer 不能为空");
        }
        if (qty <= 0) {
            throw new IllegalArgumentException("qty 必须大于 0");
        }
        if (failRate >= 1.0 || (failRate > 0 && ThreadLocalRandom.current().nextDouble() < failRate)) {
            throw new IllegalStateException("模拟落单失败（数据库异常）");
        }
        String orderNo = "SO" + LocalDate.now().format(DateTimeFormatter.BASIC_ISO_DATE)
                + "-" + String.format("%04d", sequence.incrementAndGet());
        savedCount.incrementAndGet();
        return orderNo;
    }

    public int savedCount() {
        return savedCount.get();
    }
}
