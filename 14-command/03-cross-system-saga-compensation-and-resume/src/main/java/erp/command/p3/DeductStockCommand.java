package erp.command.p3;

import java.util.HashMap;
import java.util.Map;

/** 扣库存（子系统 A）。 */
public class DeductStockCommand implements CompensableCommand {
    private final Map<String, Integer> stock = new HashMap<String, Integer>();
    private boolean executed;
    private boolean compensated;

    public DeductStockCommand() {
        stock.put("M001", Integer.valueOf(10));
    }

    public String id() {
        return "STEP_DEDUCT_STOCK";
    }

    public void execute() {
        int current = stock.get("M001").intValue();
        if (current <= 0) {
            throw new IllegalStateException("库存不足，无法扣减 M001");
        }
        stock.put("M001", Integer.valueOf(current - 1));
        executed = true;
        compensated = false;
        System.out.println("[A-库存] 扣减 M001 1，剩余=" + stock.get("M001"));
    }

    public void compensate() {
        if (compensated) {
            System.out.println("[A-库存] 补偿幂等跳过，当前=" + stock.get("M001"));
            return;
        }
        if (executed) {
            stock.put("M001", Integer.valueOf(stock.get("M001").intValue() + 1));
        }
        executed = false;
        compensated = true;
        System.out.println("[A-库存] 冲销 M001 +1，当前=" + stock.get("M001"));
    }

    public int getStock() {
        return stock.get("M001").intValue();
    }
}
