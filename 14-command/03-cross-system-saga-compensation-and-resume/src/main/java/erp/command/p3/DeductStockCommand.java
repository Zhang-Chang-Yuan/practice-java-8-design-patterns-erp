package erp.command.p3;

import java.util.*;

/**
 * 扣库存（子系统 A）
 */
public class DeductStockCommand implements CompensableCommand {
    private final Map<String, Integer> stock = new HashMap<String, Integer>();

    public DeductStockCommand() {
        // TODO: 初始化 M001=10
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public String id() {
        // TODO: 返回 STEP_DEDUCT_STOCK
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public void execute() {
        // TODO: 不足抛 IllegalStateException，成功则扣减并打印
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public void compensate() {
        // TODO: 加回去，幂等（重复补偿不影响结果）
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }
}
