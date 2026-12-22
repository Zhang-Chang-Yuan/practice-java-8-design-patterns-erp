package erp.composite.p3;

import java.util.*;

/**
 * 按钮（叶子，带权限码）
 */
public class MenuButton extends MenuNode {
    private final String permissionCode;
    private int state = CheckState.UNCHECKED;

    public MenuButton(String id, String name, String permissionCode) {
        super(id, name);
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public boolean isLeaf() {
        // TODO: 返回 true
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public List<String> permissionCodes() {
        // TODO: 勾选才返回该权限码，否则空列表
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public int checkState() {
        // TODO: 返回自身 state
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public void setChecked(boolean checked) {
        // TODO: 设置 state
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }
}
