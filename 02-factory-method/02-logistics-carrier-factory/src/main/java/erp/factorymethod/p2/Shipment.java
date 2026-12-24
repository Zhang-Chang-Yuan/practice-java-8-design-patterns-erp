package erp.factorymethod.p2;

import java.math.BigDecimal;
import java.util.Objects;

/**
 * 运单数据（不可变）。
 */
public class Shipment {
    private final String orderNo;
    private final String receiver;
    private final String address;
    private final BigDecimal weightKg;

    public Shipment(String orderNo, String receiver, String address, BigDecimal weightKg) {
        if (orderNo == null || orderNo.trim().isEmpty()) {
            throw new IllegalArgumentException("orderNo 不能为空");
        }
        if (receiver == null || receiver.trim().isEmpty()) {
            throw new IllegalArgumentException("receiver 不能为空");
        }
        if (weightKg == null || weightKg.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("weightKg 不能为空且不能为负数");
        }
        this.orderNo = orderNo.trim();
        this.receiver = receiver.trim();
        this.address = address == null ? "" : address.trim();
        this.weightKg = weightKg;
    }

    public String getOrderNo() {
        return orderNo;
    }

    public BigDecimal getWeightKg() {
        return weightKg;
    }

    public String getReceiver() {
        return receiver;
    }

    public String getAddress() {
        return address;
    }

    @Override
    public String toString() {
        return "Shipment{orderNo='" + orderNo + "', receiver='" + receiver
                + "', address='" + address + "', weightKg=" + weightKg + "}";
    }
}
