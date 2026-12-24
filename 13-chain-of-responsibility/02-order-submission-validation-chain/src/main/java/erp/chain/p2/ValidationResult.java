package erp.chain.p2;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** 校验结果。 */
public class ValidationResult {
    private final List<String> errors = new ArrayList<String>();

    public void addError(String msg) {
        if (msg == null || msg.trim().isEmpty()) {
            throw new IllegalArgumentException("错误信息不能为空");
        }
        errors.add(msg);
    }

    public boolean isValid() {
        return errors.isEmpty();
    }

    public List<String> getErrors() {
        return Collections.unmodifiableList(errors);
    }

    @Override
    public String toString() {
        return "ValidationResult{valid=" + isValid() + ", errors=" + errors + "}";
    }
}
