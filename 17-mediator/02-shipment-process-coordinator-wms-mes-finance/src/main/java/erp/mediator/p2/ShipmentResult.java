package erp.mediator.p2;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** 出库结果。 */
public class ShipmentResult {
    private final boolean success;
    private final String message;
    private final List<String> steps = new ArrayList<String>();

    public ShipmentResult(boolean success, String message) {
        this.success = success;
        this.message = message == null ? "" : message;
    }

    public void addStep(String step) {
        if (step == null || step.trim().isEmpty()) {
            throw new IllegalArgumentException("step 不能为空");
        }
        steps.add(step);
    }

    public boolean isSuccess() { return success; }
    public String getMessage() { return message; }

    public List<String> getSteps() {
        return Collections.unmodifiableList(steps);
    }

    @Override
    public String toString() {
        return "ShipmentResult{success=" + success + ", message='" + message
                + "', steps=" + steps + "}";
    }
}
