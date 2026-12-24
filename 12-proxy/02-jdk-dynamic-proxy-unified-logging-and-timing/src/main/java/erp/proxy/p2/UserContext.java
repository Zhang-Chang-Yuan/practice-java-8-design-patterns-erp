package erp.proxy.p2;

import java.util.Collections;
import java.util.HashSet;
import java.util.Locale;
import java.util.Set;

/** 当前用户上下文。 */
public class UserContext {
    private final String userId;
    private final Set<String> roles = new HashSet<String>();

    public UserContext(String userId, String... roles) {
        if (userId == null || userId.trim().isEmpty()) {
            throw new IllegalArgumentException("userId 不能为空");
        }
        this.userId = userId.trim();
        if (roles != null) {
            for (String role : roles) {
                if (role != null && !role.trim().isEmpty()) {
                    this.roles.add(role.trim().toUpperCase(Locale.ROOT));
                }
            }
        }
    }

    public boolean hasRole(String role) {
        return role != null && roles.contains(role.trim().toUpperCase(Locale.ROOT));
    }

    public String getUserId() {
        return userId;
    }

    public Set<String> getRoles() {
        return Collections.unmodifiableSet(roles);
    }
}
