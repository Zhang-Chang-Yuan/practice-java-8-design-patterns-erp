package erp.composite.p3;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** 菜单/模块（容器）。 */
public class MenuItem extends MenuNode {
    private final List<MenuNode> children = new ArrayList<MenuNode>();

    public MenuItem(String id, String name) {
        super(id, name);
    }

    public boolean isLeaf() {
        return false;
    }

    /** 维护 parent 引用，拒绝 null、重复 id 和已有父节点的节点。 */
    public void add(MenuNode child) {
        if (child == null) {
            throw new IllegalArgumentException("child 不能为空");
        }
        if (child == this) {
            throw new IllegalArgumentException("节点不能添加自己为子节点");
        }
        if (child.parent != null) {
            throw new IllegalStateException("节点 [" + child.getId() + "] 已有父节点");
        }
        for (MenuNode existing : children) {
            if (existing.getId().equals(child.getId())) {
                throw new IllegalArgumentException("子节点 id 重复: " + child.getId());
            }
        }
        child.parent = this;
        children.add(child);
        recalculateState();
        bubbleUp();
    }

    public int checkState() {
        return state;
    }

    /** 向下传播到所有子孙，再向上刷新祖先。 */
    public void setChecked(boolean checked) {
        for (MenuNode child : new ArrayList<MenuNode>(children)) {
            child.setChecked(checked);
        }
        recalculateState();
        bubbleUp();
    }

    /** 只汇总已勾选叶子的权限码。 */
    public List<String> permissionCodes() {
        List<String> codes = new ArrayList<String>();
        for (MenuNode child : children) {
            codes.addAll(child.permissionCodes());
        }
        return Collections.unmodifiableList(codes);
    }

    public void render(StringBuilder sb, int level) {
        renderLine(sb, level);
        for (MenuNode child : children) {
            child.render(sb, level + 1);
        }
    }

    /** 根据子节点状态重新计算自身状态。 */
    void recalculateState() {
        if (children.isEmpty()) {
            state = CheckState.UNCHECKED;
            return;
        }
        boolean allChecked = true;
        boolean allUnchecked = true;
        for (MenuNode child : children) {
            int childState = child.checkState();
            if (childState != CheckState.CHECKED) {
                allChecked = false;
            }
            if (childState != CheckState.UNCHECKED) {
                allUnchecked = false;
            }
        }
        if (allChecked) {
            state = CheckState.CHECKED;
        } else if (allUnchecked) {
            state = CheckState.UNCHECKED;
        } else {
            state = CheckState.PARTIAL;
        }
    }

    public List<MenuNode> getChildren() {
        return Collections.unmodifiableList(children);
    }
}
