package erp.chain.p2;

import java.util.List;

/** 校验器基类：持有 next 与 failFast，具体校验器只写 doValidate。 */
public abstract class AbstractValidator implements Validator {
    protected Validator next;
    protected boolean failFast;

    public AbstractValidator setNext(Validator next) {
        this.next = next;
        return this;
    }

    public AbstractValidator failFast(boolean failFast) {
        this.failFast = failFast;
        return this;
    }

    public void validate(OrderContext ctx, List<String> errors) {
        if (errors == null) {
            throw new IllegalArgumentException("errors 不能为空");
        }
        doValidate(ctx, errors);
        if (next != null && !(failFast && !errors.isEmpty())) {
            next.validate(ctx, errors);
        }
    }

    protected abstract void doValidate(OrderContext ctx, List<String> errors);

    public String name() {
        return getClass().getSimpleName();
    }
}
