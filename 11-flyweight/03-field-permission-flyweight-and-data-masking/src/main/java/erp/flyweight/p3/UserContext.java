package erp.flyweight.p3;

/** 用户上下文（外在状态，不存入享元）。 */
public class UserContext {
    private final String userId;
    private final String role;
    private final String dept;

    public UserContext(String userId, String role, String dept) {
        if (userId == null || userId.trim().isEmpty()) {
            throw new IllegalArgumentException("userId 不能为空");
        }
        if (role == null || role.trim().isEmpty()) {
            throw new IllegalArgumentException("role 不能为空");
        }
        this.userId = userId.trim();
        this.role = role.trim().toUpperCase(java.util.Locale.ROOT);
        this.dept = dept == null ? "" : dept.trim();
    }

    public String getRole() { return role; }
    public String getUserId() { return userId; }
    public String getDept() { return dept; }
}
