package erp.command.p1;

/** 调整库存命令：记录执行前库存，undo 按前值恢复。 */
public class AdjustStockCommand implements Command {
    private final StockReceiver receiver;
    private final String item;
    private final int delta;
    private final String operator;
    private int before = -1;
    private boolean executed;

    public AdjustStockCommand(StockReceiver receiver, String item, int delta, String operator) {
        if (receiver == null) {
            throw new IllegalArgumentException("receiver 不能为空");
        }
        if (item == null || item.trim().isEmpty()) {
            throw new IllegalArgumentException("item 不能为空");
        }
        if (operator == null || operator.trim().isEmpty()) {
            throw new IllegalArgumentException("operator 不能为空");
        }
        this.receiver = receiver;
        this.item = item.trim();
        this.delta = delta;
        this.operator = operator.trim();
    }

    public void execute() {
        before = receiver.get(item);
        receiver.adjust(item, delta);
        executed = true;
    }

    public void undo() {
        if (!executed) {
            throw new IllegalStateException("命令尚未执行，无法撤销: " + description());
        }
        // 恢复到执行前记录的绝对值，而不是简单 -delta，避免中间其它调整导致恢复错误
        int current = receiver.get(item);
        receiver.adjust(item, before - current);
        executed = false;
    }

    public String description() {
        return operator + " 调整 " + item + " 变动量=" + (delta >= 0 ? "+" + delta : String.valueOf(delta));
    }
}
