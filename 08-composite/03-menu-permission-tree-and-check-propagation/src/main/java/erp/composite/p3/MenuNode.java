package erp.composite.p3;

import java.util.List;

/** 菜单节点（叶子与容器的统一抽象）。 */
public abstract class MenuNode {
    protected final String id;
    protected final String name;
    protected MenuNode parent;
    protected int state = CheckState.UNCHECKED;

    protected MenuNode(String id, String name) {
        if (id == null || id.trim().isEmpty()) {
            throw new IllegalArgumentException("id 不能为空");
        }
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("name 不能为空");
        }
        this.id = id.trim();
        this.name = name.trim();
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public MenuNode getParent() {
        return parent;
    }

    public abstract boolean isLeaf();

    public abstract List<String> permissionCodes();

    public abstract int checkState();

    /** 叶子默认实现：直接切换自身状态。容器会覆盖以向下传播。 */
    public void setChecked(boolean checked) {
        this.state = checked ? CheckState.CHECKED : CheckState.UNCHECKED;
    }

    /** 叶子调用 add 默认抛异常。 */
    public void add(MenuNode child) {
        throw new UnsupportedOperationException("叶子节点不支持 add: " + name);
    }

    public void render(StringBuilder sb, int level) {
        renderLine(sb, level);
    }

    protected void renderLine(StringBuilder sb, int level) {
        if (sb == null) {
            throw new IllegalArgumentException("StringBuilder 不能为空");
        }
        for (int i = 0; i < level; i++) {
            sb.append("  ");
        }
        int current = checkState();
        String mark = current == CheckState.CHECKED ? "[x]"
                : current == CheckState.PARTIAL ? "[-]" : "[ ]";
        sb.append(mark).append(' ').append(name)
                .append(" (").append(CheckState.nameOf(current)).append(")\n");
    }

    /** 从当前节点向根节点逐级重算容器状态。 */
    protected void bubbleUp() {
        MenuNode current = parent;
        while (current != null) {
            if (current instanceof MenuItem) {
                ((MenuItem) current).recalculateState();
            }
            current = current.parent;
        }
    }
}
