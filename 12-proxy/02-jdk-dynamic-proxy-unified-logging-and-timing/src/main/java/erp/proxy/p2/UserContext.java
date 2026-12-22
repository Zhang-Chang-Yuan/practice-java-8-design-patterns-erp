package erp.proxy.p2;

import java.util.*;
import java.lang.reflect.*;
import java.util.function.*;

/**
 * 当前用户（与第一题同样的结构，可复用你的写法）
 */
public class UserContext {
    private final String userId;
    private final Set<String> roles = new HashSet<String>();

    public UserContext(String userId, String... roles) {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public boolean hasRole(String role) {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public String getUserId() {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }
}
