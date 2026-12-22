package erp.visitor.p3;

import java.util.*;
import java.math.BigDecimal;

/**
 * 校验访问者
 */
public class ValidationVisitor implements DocumentVisitor {
    private final List<String> errors = new ArrayList<String>();
    private String docNo;
    private BigDecimal detailSum;
    private BigDecimal total;

    public void visit(HeaderPart p) {
        // TODO: 单号为空记错误
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public void visit(DetailPart p) {
        // TODO: 明细为空记错误，并记录金额合计
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public void visit(TotalPart p) {
        // TODO: 记录合计，与明细合计比对（差 0.01 以上记错误）
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public void visit(NotePart p) {
        // TODO: 附注超过 200 字记警告
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public List<String> getErrors() {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }
}
