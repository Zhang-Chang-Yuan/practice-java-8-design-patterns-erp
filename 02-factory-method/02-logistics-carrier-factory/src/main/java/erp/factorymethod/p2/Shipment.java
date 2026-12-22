package erp.factorymethod.p2;

import java.math.BigDecimal;

/**
 * 运单数据（不可变）
 */
public class Shipment {
    private final String orderNo;
    private final String receiver;
    private final String address;
    private final BigDecimal weightKg;

    public Shipment(String orderNo, String receiver, String address, BigDecimal weightKg) {
        // TODO: 赋值，参数校验交给调用方
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public String getOrderNo() {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public BigDecimal getWeightKg() {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public String getReceiver() {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public String toString() {
        // TODO: 便于日志打印
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }
}
