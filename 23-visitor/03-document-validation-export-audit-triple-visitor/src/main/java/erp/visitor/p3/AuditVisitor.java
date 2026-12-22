package erp.visitor.p3;

import java.util.*;
import java.math.BigDecimal;

/**
 * 审计统计访问者
 */
public class AuditVisitor implements DocumentVisitor {
    private final Map<String, Integer> counts = new LinkedHashMap<String, Integer>();
    private BigDecimal amount = BigDecimal.ZERO;

    public void visit(HeaderPart p) {
        // TODO: 计数
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public void visit(DetailPart p) {
        // TODO: 计数 + 累加金额
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public void visit(TotalPart p) {
        // TODO: 计数 + 累加合计
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public void visit(NotePart p) {
        // TODO: 计数
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public String summary() {
        // TODO: 各类型数量 + 总金额
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }
}
