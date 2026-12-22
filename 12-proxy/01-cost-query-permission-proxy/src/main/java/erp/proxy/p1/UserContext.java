package erp.proxy.p1;

import java.util.*;

/**
 * 当前用户
 */
public class UserContext {
    private final String userId;
    private final Set<String> roles = new HashSet<String>();
    private boolean marginApproved;

    public UserContext(String userId, String... roles) {
        // TODO: 初始化角色集合
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public boolean hasRole(String role) {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public boolean isMarginApproved() {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public void setMarginApproved(boolean approved) {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public String getUserId() {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }
}
