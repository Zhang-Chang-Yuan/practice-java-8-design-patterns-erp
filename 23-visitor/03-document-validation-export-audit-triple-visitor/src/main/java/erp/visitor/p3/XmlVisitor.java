package erp.visitor.p3;

import java.util.*;

/**
 * XML 导出访问者
 */
public class XmlVisitor implements DocumentVisitor {
    private final StringBuilder sb = new StringBuilder("<document>\n");

    public void visit(HeaderPart p) {
        // TODO: 拼 <header docNo=... customer=.../>
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public void visit(DetailPart p) {
        // TODO: 拼 <details><amount>...</amount></details>
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public void visit(TotalPart p) {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public void visit(NotePart p) {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public String xml() {
        // TODO: 补 </document> 后返回
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public void visitAll(List<DocumentPart> parts) {
        // TODO: 遍历 accept 自己
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }
}
