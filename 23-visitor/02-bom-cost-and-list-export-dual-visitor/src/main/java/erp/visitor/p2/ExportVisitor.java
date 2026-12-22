package erp.visitor.p2;

import java.util.*;

/**
 * 清单导出访问者
 */
public class ExportVisitor implements BomVisitor {
    private final List<String> lines = new ArrayList<String>();
    private int level;

    public void visit(MaterialNode node) {
        // TODO: 按 level 缩进输出
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public void visit(AssemblyNode node) {
        // TODO: 输出后 level++ 递归子件再 level--
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public List<String> getLines() {
        // TODO: 只读视图
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }
}
