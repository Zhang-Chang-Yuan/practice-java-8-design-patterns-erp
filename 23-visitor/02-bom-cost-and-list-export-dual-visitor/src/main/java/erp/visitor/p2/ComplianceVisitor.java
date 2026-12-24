package erp.visitor.p2;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** 加分项：合规检查访问者，检查是否含禁用编码（X 前缀）；不修改元素类。 */
public class ComplianceVisitor implements BomVisitor {
    private final List<String> violations = new ArrayList<String>();

    public void visit(MaterialNode node) {
        checkCode(node.code());
    }

    public void visit(AssemblyNode node) {
        checkCode(node.code());
        for (BomElement child : node.getChildren()) {
            child.accept(this);
        }
    }

    private void checkCode(String code) {
        if (code.startsWith("X")) {
            violations.add("禁用物料: " + code);
        }
    }

    public List<String> getViolations() {
        return Collections.unmodifiableList(new ArrayList<String>(violations));
    }
}
