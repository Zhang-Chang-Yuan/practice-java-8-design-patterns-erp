package erp.prototype.p2;

import java.math.BigDecimal;

/** BOM 多级结构深拷贝验收演示。 */
public class Demo {
    public static void main(String[] args) {
        BomNode root = new BomNode("A", "成品 A", BigDecimal.ONE);
        BomNode semi = new BomNode("B", "半成品 B", new BigDecimal("2"));
        BomNode raw = new BomNode("C", "原料 C", new BigDecimal("3"));
        root.addChild(semi);
        semi.addChild(raw);

        check(root.totalQtyOf("C").compareTo(new BigDecimal("6")) == 0,
                "原树 C 总需求应为 1*2*3=6");
        System.out.println("--- 原 BOM 树 ---");
        root.printTree();

        BomNode clonedRoot = root.deepClone();
        check(clonedRoot.getParent() == null, "克隆根节点 parent 应为 null");
        check(clonedRoot != root, "克隆根节点应为新对象");
        BomNode clonedSemi = clonedRoot.getChildren().get(0);
        BomNode clonedRaw = clonedSemi.getChildren().get(0);
        check(clonedSemi.getParent() == clonedRoot, "克隆子节点 parent 应指向克隆根");
        check(clonedRaw.getParent() == clonedSemi, "克隆孙节点 parent 应指向克隆父节点");
        check(clonedSemi != semi && clonedRaw != raw, "克隆节点不能复用原节点对象");

        clonedSemi.setQty(new BigDecimal("4"));
        check(root.totalQtyOf("C").compareTo(new BigDecimal("6")) == 0,
                "修改克隆体不应改变原树 C 总需求");
        check(clonedRoot.totalQtyOf("C").compareTo(new BigDecimal("12")) == 0,
                "克隆树 C 总需求应为 1*4*3=12");
        System.out.println("--- 克隆并修改 B 用量为 4 后的 BOM 树 ---");
        clonedRoot.printTree();

        try {
            root.getChildren().add(raw);
            throw new AssertionError("getChildren() 应返回只读视图");
        } catch (UnsupportedOperationException expected) {
            // 预期
        }
        try {
            BomNode another = new BomNode("D", "另一个成品", BigDecimal.ONE);
            another.addChild(clonedRaw);
            throw new AssertionError("已有 parent 的节点不应重复挂载");
        } catch (IllegalStateException expected) {
            check(expected.getMessage().contains("已有父节点"), "异常应说明已有父节点");
        }
        try {
            root.addChild(null);
            throw new AssertionError("null 子节点应抛异常");
        } catch (IllegalArgumentException expected) {
            // 预期
        }
        System.out.println("[PASS] 05-2 BOM 多级结构深拷贝全部验收项通过");
    }

    private static void check(boolean condition, String message) {
        if (!condition) {
            throw new AssertionError(message);
        }
    }
}
