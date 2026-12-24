package erp.state.p2;

import java.util.List;

/** 采购申请审批状态与可编辑字段验收演示。 */
public class Demo {
    public static void main(String[] args) {
        PurchaseApply apply = new PurchaseApply("PR-2026-001");
        apply.setOperator("张三");
        check("草稿".equals(apply.getState().name()), "初始应为草稿");
        check(apply.getState().editableFields().contains("amount")
                        && apply.getState().editableFields().contains("item")
                        && apply.getState().editableFields().contains("reason"),
                "草稿可编辑字段应包含 item/amount/reason");

        // 草稿阶段可编辑
        apply.edit("item", "服务器");
        apply.edit("amount", "10000.00");
        check("服务器".equals(apply.get("item")) && "10000.00".equals(apply.get("amount")),
                "草稿编辑字段应生效");

        // 提交 -> 审批中
        apply.submit();
        check("审批中".equals(apply.getState().name()), "提交后应为审批中");
        check(apply.history().size() == 1, "第一次状态变化应记录 1 条");

        // 审批中不能编辑
        try {
            apply.edit("amount", "12000.00");
            throw new AssertionError("审批中编辑应被拒绝");
        } catch (IllegalStateException expected) {
            check(expected.getMessage().contains("审批中"),
                    "异常消息应包含当前状态: " + expected.getMessage());
            check("10000.00".equals(apply.get("amount")), "被拒编辑不能改变字段");
            System.out.println("[捕获] " + expected.getMessage());
        }

        // 驳回 -> 已驳回，可编辑
        apply.setOperator("李四");
        apply.reject("预算不足");
        check("已驳回".equals(apply.getState().name()), "驳回后应为已驳回");
        check("预算不足".equals(apply.get("reason")), "驳回原因应写入 reason");
        apply.edit("amount", "8000.00");
        apply.edit("reason", "重新调整预算");
        check("8000.00".equals(apply.get("amount")), "驳回后可编辑金额");
        System.out.println("驳回后编辑金额=" + apply.get("amount")
                + ", 原因=" + apply.get("reason"));

        // 重新提交：清空上次驳回原因，历史仍保留
        apply.setOperator("张三");
        apply.submit();
        check("审批中".equals(apply.getState().name()), "重新提交后应为审批中");
        check("".equals(apply.get("reason")), "重新提交应清空驳回原因");
        check(apply.history().size() == 3, "重新提交后历史应有 3 条");

        // 通过 -> 已通过，不可编辑
        apply.setOperator("王五");
        apply.approve();
        check("已通过".equals(apply.getState().name()), "审批通过后应为已通过");
        check(apply.history().size() == 4, "最终历史应有 4 次状态变化");

        try {
            apply.edit("amount", "9000.00");
            throw new AssertionError("已通过后修改价格应被拒绝");
        } catch (IllegalStateException expected) {
            check(expected.getMessage().contains("已通过"),
                    "异常消息应包含当前状态 已通过: " + expected.getMessage());
            check(expected.getMessage().contains("amount"),
                    "异常消息应指出被拒字段: " + expected.getMessage());
            System.out.println("[捕获] " + expected.getMessage());
        }
        check("8000.00".equals(apply.get("amount")), "被拒后金额保持不变");

        List<String> history = apply.history();
        check(history.size() == 4, "history 应完整记录 4 次状态变化，实际=" + history.size());
        check(history.get(0).contains("草稿 -> 审批中")
                        && history.get(1).contains("审批中 -> 已驳回")
                        && history.get(2).contains("已驳回 -> 审批中")
                        && history.get(3).contains("审批中 -> 已通过"),
                "历史状态顺序不正确: " + history);
        for (String line : history) {
            check(line.contains("操作人="), "历史应包含操作人: " + line);
            System.out.println("  history: " + line);
        }
        try {
            history.add("HACK");
            throw new AssertionError("history() 应返回只读列表");
        } catch (UnsupportedOperationException expected) {
            // 预期
        }

        // 草稿编辑白名单校验
        PurchaseApply draft = new PurchaseApply("PR-DRAFT");
        try {
            draft.edit("supplier", "非法字段");
            throw new AssertionError("不在白名单的字段应被拒绝");
        } catch (IllegalStateException expected) {
            check(expected.getMessage().contains("草稿")
                            && expected.getMessage().contains("supplier"),
                    "白名单异常应说明状态与字段: " + expected.getMessage());
        }
        System.out.println("[PASS] 20-2 采购申请审批状态与可编辑字段全部验收项通过");
    }

    private static void check(boolean condition, String message) {
        if (!condition) {
            throw new AssertionError(message);
        }
    }
}
