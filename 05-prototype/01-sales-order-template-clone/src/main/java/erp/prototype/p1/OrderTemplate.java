package erp.prototype.p1;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** 订单模板（可克隆）。 */
public class OrderTemplate implements Cloneable {
    private String name;
    private String customer;
    private String address;
    private String payTerm;
    private String orderNo;
    private LocalDate orderDate;
    private String status = "DRAFT";
    private List<OrderLine> lines = new ArrayList<OrderLine>();

    /**
     * 深拷贝明细列表及每个 OrderLine，并重置订单号、日期与状态。
     */
    @Override
    public OrderTemplate clone() {
        try {
            OrderTemplate copy = (OrderTemplate) super.clone();
            List<OrderLine> clonedLines = new ArrayList<OrderLine>(lines.size());
            for (OrderLine line : lines) {
                clonedLines.add(line.clone());
            }
            copy.lines = clonedLines;
            copy.orderNo = null;
            copy.orderDate = null;
            copy.status = "DRAFT";
            return copy;
        } catch (CloneNotSupportedException e) {
            throw new IllegalStateException("OrderTemplate 不支持克隆", e);
        }
    }

    public void addLine(OrderLine line) {
        if (line == null) {
            throw new IllegalArgumentException("line 不能为空");
        }
        lines.add(line);
    }

    public List<OrderLine> getLines() {
        return Collections.unmodifiableList(lines);
    }

    public void setCustomer(String customer) { this.customer = customer; }
    public String getCustomer() { return customer; }
    public void setName(String name) { this.name = name; }
    public String getName() { return name; }
    public void setAddress(String address) { this.address = address; }
    public String getAddress() { return address; }
    public void setPayTerm(String payTerm) { this.payTerm = payTerm; }
    public String getPayTerm() { return payTerm; }
    public void setOrderNo(String orderNo) { this.orderNo = orderNo; }
    public String getOrderNo() { return orderNo; }
    public void setOrderDate(LocalDate orderDate) { this.orderDate = orderDate; }
    public LocalDate getOrderDate() { return orderDate; }
    public String getStatus() { return status; }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("OrderTemplate{name='").append(name)
                .append("', customer='").append(customer)
                .append("', orderNo='").append(orderNo)
                .append("', orderDate=").append(orderDate)
                .append(", status='").append(status)
                .append("', lines=").append(lines.size()).append("}\n");
        for (OrderLine line : lines) {
            sb.append("  - ").append(line).append('\n');
        }
        return sb.toString();
    }
}
