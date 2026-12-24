package erp.visitor.p3;

import java.math.BigDecimal;
import java.util.List;

/** XML 导出访问者。 */
public class XmlVisitor implements DocumentVisitor {
    private final StringBuilder sb = new StringBuilder("<document>\n");
    private boolean closed;

    public void visit(HeaderPart p) {
        sb.append("  <header docNo=\"").append(escape(p.getDocNo()))
                .append("\" customer=\"").append(escape(p.getCustomer()))
                .append("\"/>\n");
    }

    public void visit(DetailPart p) {
        sb.append("  <details>\n");
        for (BigDecimal amount : p.getAmounts()) {
            sb.append("    <amount>").append(amount.toPlainString())
                    .append("</amount>\n");
        }
        sb.append("  </details>\n");
    }

    public void visit(TotalPart p) {
        sb.append("  <total>").append(p.getTotal().toPlainString())
                .append("</total>\n");
    }

    public void visit(NotePart p) {
        sb.append("  <note>").append(escape(p.getNote())).append("</note>\n");
    }

    public String xml() {
        if (!closed) {
            sb.append("</document>\n");
            closed = true;
        }
        return sb.toString();
    }

    public void visitAll(List<DocumentPart> parts) {
        if (parts == null) {
            throw new IllegalArgumentException("parts 不能为空");
        }
        for (DocumentPart part : parts) {
            if (part != null) {
                part.accept(this);
            }
        }
    }

    private static String escape(String value) {
        if (value == null) {
            return "";
        }
        return value.replace("&", "&amp;").replace("<", "&lt;")
                .replace(">", "&gt;").replace("\"", "&quot;")
                .replace("'", "&apos;");
    }
}
