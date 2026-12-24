package erp.visitor.p2;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** 清单导出访问者：按层级缩进输出。 */
public class ExportVisitor implements BomVisitor {
    private final List<String> lines = new ArrayList<String>();
    private int level;

    public void visit(MaterialNode node) {
        addLine(node.code(), node.getName(), node.getQty());
    }

    public void visit(AssemblyNode node) {
        addLine(node.code(), node.getName(), node.getQty());
        level++;
        try {
            for (BomElement child : node.getChildren()) {
                child.accept(this);
            }
        } finally {
            level--;
        }
    }

    private void addLine(String code, String name, BigDecimal qty) {
        StringBuilder indent = new StringBuilder();
        for (int i = 0; i < level; i++) {
            indent.append("  ");
        }
        lines.add(indent + "L" + level + " " + code + " " + name
                + " 用量=" + qty.toPlainString());
    }

    public List<String> getLines() {
        return Collections.unmodifiableList(new ArrayList<String>(lines));
    }
}
