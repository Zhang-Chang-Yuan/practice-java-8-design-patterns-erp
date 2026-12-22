package erp.command.p1;

/**
 * 调整库存命令
 */
public class AdjustStockCommand implements Command {
    private final StockReceiver receiver;
    private final String item;
    private final int delta;
    private final String operator;
    private int before = -1;

    public AdjustStockCommand(StockReceiver receiver, String item, int delta, String operator) {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public void execute() {
        // TODO: 记录 before 后 adjust
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public void undo() {
        // TODO: 未执行过则抛 IllegalStateException
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public String description() {
        // TODO: 操作人 + item + delta
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }
}
