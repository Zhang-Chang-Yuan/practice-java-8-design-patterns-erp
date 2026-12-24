package erp.iterator.p2;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;

/** BOM 树 DFS/BFS 迭代器验收演示。 */
public class Demo {
    public static void main(String[] args) {
        BomNode a = new BomNode("A", "整机A", new BigDecimal("1"));
        BomNode b = new BomNode("B", "组件B", new BigDecimal("2"));
        BomNode c = new BomNode("C", "组件C", new BigDecimal("1"));
        BomNode b1 = new BomNode("B1", "零件B1", new BigDecimal("4"));
        BomNode b2 = new BomNode("B2", "零件B2", new BigDecimal("6"));
        b.addChild(b1).addChild(b2);
        a.addChild(b).addChild(c);
        BomTree tree = new BomTree(a);

        List<String> dfs = traverse(tree.iterator(true), tree, "DFS");
        List<String> bfs = traverse(tree.iterator(false), tree, "BFS");
        check(dfs.equals(Arrays.asList("A", "B", "B1", "B2", "C")),
                "DFS 顺序应为 A,B,B1,B2,C，实际=" + dfs);
        check(bfs.equals(Arrays.asList("A", "B", "C", "B1", "B2")),
                "BFS 顺序应为 A,B,C,B1,B2，实际=" + bfs);
        check(dfs.size() == bfs.size() && dfs.size() == tree.size(),
                "两种遍历节点数应与 size() 一致");
        check(tree.levelOf(b1) == 2, "第 3 层节点 levelOf 应返回 2，实际=" + tree.levelOf(b1));

        // 默认 iterator() 是 DFS
        List<String> defaultOrder = new ArrayList<String>();
        for (BomNode node : tree) {
            defaultOrder.add(node.getCode());
        }
        check(defaultOrder.equals(dfs), "默认 iterator() 应为 DFS");

        // 异常/边界分支
        try {
            tree.levelOf(new BomNode("X", "外部节点"));
            throw new AssertionError("不属于当前树的节点应被拒绝");
        } catch (IllegalArgumentException expected) {
            // 预期
        }
        try {
            b.getChildren().add(new BomNode("Z", "非法"));
            throw new AssertionError("getChildren 应返回只读视图");
        } catch (UnsupportedOperationException expected) {
            // 预期
        }
        try {
            b.addChild(null);
            throw new AssertionError("addChild(null) 应被拒绝");
        } catch (IllegalArgumentException expected) {
            // 预期
        }
        try {
            new BomTree(null);
            throw new AssertionError("BomTree(null) 应被拒绝");
        } catch (IllegalArgumentException expected) {
            // 预期
        }
        BomIterator empty = new BomIterator(null, true);
        check(!empty.hasNext(), "空 BOM 迭代器 hasNext 应为 false");
        try {
            empty.next();
            throw new AssertionError("空迭代器 next 应抛 NoSuchElementException");
        } catch (NoSuchElementException expected) {
            // 预期
        }
        try {
            tree.iterator().remove();
            throw new AssertionError("remove 应抛 UnsupportedOperationException");
        } catch (UnsupportedOperationException expected) {
            // 预期
        }
        System.out.println("[PASS] 16-2 BOM 树 DFS/BFS 迭代器全部验收项通过");
    }

    private static void check(boolean condition, String message) {
        if (!condition) {
            throw new AssertionError(message);
        }
    }

    private static List<String> traverse(Iterator<BomNode> iterator, BomTree tree, String label) {
        List<String> codes = new ArrayList<String>();
        System.out.println("--- " + label + " ---");
        while (iterator.hasNext()) {
            BomNode node = iterator.next();
            int level = tree.levelOf(node);
            codes.add(node.getCode());
            StringBuilder indent = new StringBuilder();
            for (int i = 0; i < level; i++) {
                indent.append("  ");
            }
            System.out.println(indent + node.getCode() + " " + node.getName()
                    + " qty=" + node.getQty() + " level=" + level);
        }
        return codes;
    }
}
