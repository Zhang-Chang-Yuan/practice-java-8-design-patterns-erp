package erp.proxy.p1;

import java.util.Collections;
import java.util.HashSet;
import java.util.Locale;
import java.util.Set;

/** 当前用户上下文。 */
public class UserContext {
    private final String userId;
    private final Set<String> roles = new HashSet<String>();
    private boolean marginApproved;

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

    public boolean isMarginApproved() {
        return marginApproved;
    }

    public void setMarginApproved(boolean approved) {
        this.marginApproved = approved;
    }

    public String getUserId() {
        return userId;
    }

    public Set<String> getRoles() {
        return Collections.unmodifiableSet(roles);
    }
}
