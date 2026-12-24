package erp.visitor.p3;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/** 加分项：新增 JSON 导出访问者，元素类一行不改。 */
public class JsonVisitor implements DocumentVisitor {
    private final List<String> fragments = new ArrayList<String>();

    public void visit(HeaderPart p) {
        fragments.add("\"header\":{\"docNo\":\"" + escape(p.getDocNo())
                + "\",\"customer\":\"" + escape(p.getCustomer()) + "\"}");
    }

    public void visit(DetailPart p) {
        StringBuilder sb = new StringBuilder("\"details\":[");
        List<BigDecimal> amounts = p.getAmounts();
        for (int i = 0; i < amounts.size(); i++) {
            if (i > 0) {
                sb.append(',');
            }
            sb.append(amounts.get(i).toPlainString());
        }
        fragments.add(sb.append(']').toString());
    }

    public void visit(TotalPart p) {
        fragments.add("\"total\":" + p.getTotal().toPlainString());
    }

    public void visit(NotePart p) {
        fragments.add("\"note\":\"" + escape(p.getNote()) + "\"");
    }

    public String json() {
        StringBuilder sb = new StringBuilder("{");
        for (int i = 0; i < fragments.size(); i++) {
            if (i > 0) {
                sb.append(',');
            }
            sb.append(fragments.get(i));
        }
        return sb.append('}').toString();
    }

    private static String escape(String value) {
        if (value == null) {
            return "";
        }
        return value.replace("\\", "\\\\").replace("\"", "\\\"")
                .replace("\n", "\\n").replace("\r", "\\r");
    }
}
