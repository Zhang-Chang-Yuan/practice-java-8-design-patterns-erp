package erp.composite.p3;

import java.util.*;

/**
 * 菜单/模块（容器）
 */
public class MenuItem extends MenuNode {
    private final List<MenuNode> children = new ArrayList<MenuNode>();
    private int state = CheckState.UNCHECKED;

    public MenuItem(String id, String name) {
        super(id, name);
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public boolean isLeaf() {
        // TODO: 返回 false
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public void add(MenuNode child) {
        // TODO: 维护 parent + 拒绝重复
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public int checkState() {
        // TODO: 由子节点状态汇总（全选/部分/全不选）
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public void setChecked(boolean checked) {
        // TODO: 向下传播给所有子节点，并向上刷新父节点
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public List<String> permissionCodes() {
        // TODO: 汇总所有子节点的权限码
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    private void refreshParent() {
        // TODO: 子节点变化后向上冒泡
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }
}
