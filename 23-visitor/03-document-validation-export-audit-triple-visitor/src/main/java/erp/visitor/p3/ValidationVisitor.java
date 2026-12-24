package erp.visitor.p3;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * 校验访问者：跨元素状态在访问者字段维护。
 * 合计与明细的比对延迟到 getErrors() 时执行，避免元素遍历顺序影响结果。
 */
public class ValidationVisitor implements DocumentVisitor {
    private static final BigDecimal TOLERANCE = new BigDecimal("0.01");

    private final List<String> errors = new ArrayList<String>();
    private BigDecimal detailSum = BigDecimal.ZERO;
    private BigDecimal total;
    private boolean detailSeen;
    private boolean detailEmpty;
    private boolean totalSeen;
    private boolean crossChecked;

    public void visit(HeaderPart p) {
        if (p.getDocNo() == null || p.getDocNo().trim().isEmpty()) {
            errors.add("单号不能为空");
        }
    }

    public void visit(DetailPart p) {
        detailSeen = true;
        if (p.getAmounts().isEmpty()) {
            detailEmpty = true;
            errors.add("明细不能为空");
        } else {
            detailSum = p.sum();
        }
    }

    public void visit(TotalPart p) {
        // 只记录合计；与明细的比对在 getErrors() 统一执行，避免访问顺序依赖
        totalSeen = true;
        total = p.getTotal();
    }

    public void visit(NotePart p) {
        if (p.getNote() != null && p.getNote().length() > 200) {
            errors.add("警告: 附注超过 200 字，实际=" + p.getNote().length());
        }
    }

    private void ensureCrossChecked() {
        if (crossChecked) {
            return;
        }
        crossChecked = true;
        if (detailSeen && totalSeen && !detailEmpty) {
            BigDecimal diff = total.subtract(detailSum).abs();
            if (diff.compareTo(TOLERANCE) > 0) {
                errors.add("合计与明细不一致: 合计=" + total.toPlainString()
                        + ", 明细合计=" + detailSum.toPlainString()
                        + ", 差额=" + diff.toPlainString());
            }
        }
    }

    public List<String> getErrors() {
        ensureCrossChecked();
        return Collections.unmodifiableList(new ArrayList<String>(errors));
    }

    public boolean isValid() {
        return getErrors().isEmpty();
    }

    public BigDecimal getDetailSum() {
        return detailSum;
    }
}
