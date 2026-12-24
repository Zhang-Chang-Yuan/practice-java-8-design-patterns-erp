package erp.composite.p3;

import java.util.Collections;
import java.util.List;

/** 按钮（叶子，带权限码）。 */
public class MenuButton extends MenuNode {
    private final String permissionCode;

    public MenuButton(String id, String name, String permissionCode) {
        super(id, name);
        if (permissionCode == null || permissionCode.trim().isEmpty()) {
            throw new IllegalArgumentException("permissionCode 不能为空");
        }
        this.permissionCode = permissionCode.trim();
    }

    public boolean isLeaf() {
        return true;
    }

    /** 只有已勾选时返回权限码，否则返回空列表。 */
    public List<String> permissionCodes() {
        if (state == CheckState.CHECKED) {
            return Collections.singletonList(permissionCode);
        }
        return Collections.emptyList();
    }

    public int checkState() {
        return state;
    }

    public void setChecked(boolean checked) {
        super.setChecked(checked);
        bubbleUp();
    }

    public String getPermissionCode() {
        return permissionCode;
    }
}
