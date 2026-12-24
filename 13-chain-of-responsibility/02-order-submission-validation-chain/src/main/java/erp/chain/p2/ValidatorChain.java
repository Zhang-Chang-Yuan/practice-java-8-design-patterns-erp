package erp.chain.p2;

import java.util.ArrayList;
import java.util.List;

/** 校验链组装器：add 时自动串联 next。 */
public class ValidatorChain {
    private final List<Validator> validators = new ArrayList<Validator>();
    private Validator head;

    public ValidatorChain add(Validator validator) {
        if (validator == null) {
            throw new IllegalArgumentException("validator 不能为空");
        }
        if (!(validator instanceof AbstractValidator)) {
            throw new IllegalArgumentException("链节点必须继承 AbstractValidator");
        }
        if (head == null) {
            head = validator;
        } else {
            Validator previous = validators.get(validators.size() - 1);
            ((AbstractValidator) previous).setNext(validator);
        }
        validators.add(validator);
        return this;
    }

    public ValidationResult validate(OrderContext ctx, boolean failFast) {
        ValidationResult result = new ValidationResult();
        if (ctx == null) {
            result.addError("OrderContext 不能为空");
            return result;
        }
        if (head == null) {
            return result;
        }
        // failFast 是方法参数：每次调用前同步到链上每个节点
        for (Validator validator : validators) {
            ((AbstractValidator) validator).failFast(failFast);
        }
        List<String> errors = new ArrayList<String>();
        head.validate(ctx, errors);
        for (String error : errors) {
            result.addError(error);
        }
        return result;
    }

    public List<Validator> getValidators() {
        return java.util.Collections.unmodifiableList(validators);
    }
}
