package erp.chain.p1;

import java.util.*;
import java.nio.file.*;

/**
 * 审批结果
 */
public class ApprovalResult {
    private final boolean approved;
    private final String approver;
    private final List<String> path = new ArrayList<String>();
    private final String message;

    public ApprovalResult(boolean approved, String approver, String message) {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public void addPath(String role) {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public boolean isApproved() {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public String getApprover() {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public String toString() {
        // TODO: 含路径
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }
}
