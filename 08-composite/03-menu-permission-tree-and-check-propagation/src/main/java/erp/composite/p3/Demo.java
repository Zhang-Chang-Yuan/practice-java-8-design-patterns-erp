package erp.composite.p3;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/** 菜单权限树与勾选传播验收演示。 */
public class Demo {
    public static void main(String[] args) {
        MenuItem root = new MenuItem("root", "系统权限");
        MenuItem order = new MenuItem("order", "订单管理");
        MenuItem orderList = new MenuItem("order:list", "订单列表");
        MenuButton view = new MenuButton("order:view", "查看订单", "order:view");
        MenuButton create = new MenuButton("order:create", "新增订单", "order:create");
        MenuButton cancel = new MenuButton("order:cancel", "取消订单", "order:cancel");
        orderList.add(view);
        orderList.add(create);
        orderList.add(cancel);

        MenuItem orderAudit = new MenuItem("order:audit", "订单审核");
        MenuButton approve = new MenuButton("order:approve", "审核订单", "order:approve");
        orderAudit.add(approve);

        MenuItem stock = new MenuItem("stock", "库存管理");
        MenuButton stockView = new MenuButton("stock:view", "查看库存", "stock:view");
        stock.add(stockView);

        order.add(orderList);
        order.add(orderAudit);
        root.add(order);
        root.add(stock);

        // 1. 只勾一个按钮：父菜单必须是 PARTIAL，而不是 CHECKED
        view.setChecked(true);
        check(view.checkState() == CheckState.CHECKED, "view 应为 CHECKED");
        check(orderList.checkState() == CheckState.PARTIAL, "只勾一个按钮时父菜单应 PARTIAL");
        check(order.checkState() == CheckState.PARTIAL, "订单管理应为 PARTIAL");
        check(root.checkState() == CheckState.PARTIAL, "根节点应为 PARTIAL");
        List<String> oneCode = root.permissionCodes();
        check(oneCode.equals(Collections.singletonList("order:view")),
                "只应返回已勾选的 order:view");
        System.out.println("--- 只勾选一个按钮 ---");
        System.out.print(render(root));
        System.out.println("权限码=" + oneCode);

        // 2. 勾选中间菜单：向下级联，向上冒泡
        orderList.setChecked(true);
        check(view.checkState() == CheckState.CHECKED
                && create.checkState() == CheckState.CHECKED
                && cancel.checkState() == CheckState.CHECKED,
                "勾选订单列表后其全部按钮应 CHECKED");
        check(orderList.checkState() == CheckState.CHECKED, "订单列表应为 CHECKED");
        check(order.checkState() == CheckState.PARTIAL, "订单管理因审核未选应 PARTIAL");
        check(root.checkState() == CheckState.PARTIAL, "根节点因库存未选应 PARTIAL");
        List<String> threeCodes = sorted(root.permissionCodes());
        check(threeCodes.equals(Arrays.asList("order:cancel", "order:create", "order:view")),
                "应只返回订单列表下三个已勾选权限码，实际=" + threeCodes);
        System.out.println("--- 勾选中间菜单 订单列表 ---");
        System.out.print(render(root));
        System.out.println("权限码=" + threeCodes);

        // 3. 勾选更高层菜单，验证多级向下传播
        order.setChecked(true);
        check(order.checkState() == CheckState.CHECKED, "订单管理应 CHECKED");
        check(approve.checkState() == CheckState.CHECKED, "审核按钮应被级联勾选");
        check(root.checkState() == CheckState.PARTIAL, "根节点因库存未选仍应 PARTIAL");
        List<String> fourCodes = sorted(root.permissionCodes());
        check(fourCodes.equals(Arrays.asList(
                "order:approve", "order:cancel", "order:create", "order:view")),
                "应返回 4 个已勾选权限码，实际=" + fourCodes);
        System.out.println("--- 勾选订单管理 ---");
        System.out.print(render(root));
        System.out.println("权限码=" + fourCodes);

        // 4. 全选根节点，全部状态 CHECKED；再全不选
        root.setChecked(true);
        check(root.checkState() == CheckState.CHECKED, "全选后根节点应为 CHECKED");
        check(sorted(root.permissionCodes()).size() == 5, "全选后应有 5 个权限码");
        System.out.println("--- 全选根节点 ---");
        System.out.print(render(root));

        root.setChecked(false);
        check(root.checkState() == CheckState.UNCHECKED, "全不选后根节点应为 UNCHECKED");
        check(root.permissionCodes().isEmpty(), "全不选后权限码应为空");

        // 5. 叶子 add 与非法输入
        try {
            view.add(new MenuButton("x", "子节点", "x:code"));
            throw new AssertionError("MenuButton.add 应抛 UnsupportedOperationException");
        } catch (UnsupportedOperationException expected) {
            // 预期
        }
        try {
            root.add(null);
            throw new AssertionError("add(null) 应抛 IllegalArgumentException");
        } catch (IllegalArgumentException expected) {
            // 预期
        }
        try {
            order.add(new MenuButton("order:audit", "重复 id", "dup"));
            throw new AssertionError("重复 id 应被拒绝");
        } catch (IllegalArgumentException expected) {
            check(expected.getMessage().contains("重复"), "异常信息应提示重复");
        }
        try {
            CheckState.nameOf(99);
            throw new AssertionError("非法状态应抛 IllegalArgumentException");
        } catch (IllegalArgumentException expected) {
            // 预期
        }
        System.out.println("[PASS] 08-3 菜单权限树与勾选传播全部验收项通过");
    }

    private static String render(MenuNode root) {
        StringBuilder sb = new StringBuilder();
        root.render(sb, 0);
        return sb.toString();
    }

    private static List<String> sorted(List<String> values) {
        List<String> copy = new ArrayList<String>(values);
        Collections.sort(copy);
        return copy;
    }

    private static void check(boolean condition, String message) {
        if (!condition) {
            throw new AssertionError(message);
        }
    }
}
