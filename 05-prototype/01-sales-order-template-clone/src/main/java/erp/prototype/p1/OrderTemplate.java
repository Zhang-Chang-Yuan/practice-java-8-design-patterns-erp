package erp.prototype.p1;

import java.util.*;
import java.time.*;

/**
 * 订单模板（可克隆）
 */
public class OrderTemplate implements Cloneable {
    private String name;
    private String customer;
    private String address;
    private String payTerm;
    private String orderNo;
    private LocalDate orderDate;
    private String status = "DRAFT";
    private List<OrderLine> lines = new ArrayList<OrderLine>();

    public OrderTemplate clone() {
        // TODO: 深拷贝 lines，重置 orderNo/orderDate/status；异常用 IllegalStateException 包一层
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public void addLine(OrderLine line) {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public List<OrderLine> getLines() {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public void setCustomer(String customer) {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public String toString() {
        // TODO: 打印 name 与所有明细
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }
}
