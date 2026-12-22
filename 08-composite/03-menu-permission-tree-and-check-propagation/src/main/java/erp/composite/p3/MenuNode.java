package erp.composite.p3;

import java.util.*;

/**
 * 菜单节点（统一接口）
 */
public abstract class MenuNode {
    protected final String id;
    protected final String name;
    protected MenuNode parent;

    protected MenuNode(String id, String name) {
        // TODO: 保存 id/name
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    /** TODO: 是否叶子 */
    public abstract boolean isLeaf();

    /** TODO: 所有叶子权限码 */
    public abstract List<String> permissionCodes();

    /** TODO: 勾选状态 */
    public abstract int checkState();

    public void setChecked(boolean checked) {
        // TODO: 抽象类里给默认实现（叶子）= 直接设置自身状态
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public void add(MenuNode child) {
        // TODO: 默认抛 UnsupportedOperationException
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public void render(StringBuilder sb, int level) {
        // TODO: 输出缩进文本，含状态符号 [x]/[ ]/[-]
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }
}
