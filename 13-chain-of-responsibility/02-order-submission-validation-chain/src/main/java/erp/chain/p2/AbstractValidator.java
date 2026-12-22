package erp.chain.p2;

import java.util.*;

/**
 * 校验器基类（持 next + failFast）
 */
public abstract class AbstractValidator implements Validator {
    protected Validator next;
    protected boolean failFast;

    public AbstractValidator setNext(Validator next) {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public AbstractValidator failFast(boolean failFast) {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public void validate(OrderContext ctx, List<String> errors) {
        // TODO: 先 doValidate，再按 failFast/errors 决定是否转发
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    /** TODO: 具体校验逻辑 */
    protected abstract void doValidate(OrderContext ctx, List<String> errors);

    public String name() {
        // TODO: 返回类名简化版
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }
}
