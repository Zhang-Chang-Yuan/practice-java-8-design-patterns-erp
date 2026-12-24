package erp.decorator.p1;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** 计价上下文。装饰器只允许读取，不允许修改。 */
public class OrderContext {
    private final List<OrderLine> lines = new ArrayList<OrderLine>();
    private String memberLevel = "V0";

    public void addLine(OrderLine line) {
        if (line == null) {
            throw new IllegalArgumentException("line 不能为空");
        }
        lines.add(line);
    }

    public List<OrderLine> getLines() {
        return Collections.unmodifiableList(lines);
    }

    public String getMemberLevel() {
        return memberLevel;
    }

    public void setMemberLevel(String level) {
        if (level == null || level.trim().isEmpty()) {
            throw new IllegalArgumentException("memberLevel 不能为空");
        }
        this.memberLevel = level.trim();
    }

    @Override
    public String toString() {
        return "OrderContext{memberLevel='" + memberLevel + "', lines=" + lines + "}";
    }
}
