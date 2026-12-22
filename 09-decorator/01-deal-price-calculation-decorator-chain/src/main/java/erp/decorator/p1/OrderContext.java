package erp.decorator.p1;

import java.util.*;

/**
 * 计价上下文
 */
public class OrderContext {
    private final List<OrderLine> lines = new ArrayList<OrderLine>();
    private String memberLevel = "V0";

    public void addLine(OrderLine line) {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public List<OrderLine> getLines() {
        // TODO: 只读视图
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public String getMemberLevel() {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public void setMemberLevel(String level) {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }
}
