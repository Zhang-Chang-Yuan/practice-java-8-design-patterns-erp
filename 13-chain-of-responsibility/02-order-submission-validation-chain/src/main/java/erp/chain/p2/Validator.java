package erp.chain.p2;

import java.util.List;

/** 订单校验器。 */
public interface Validator {
    /** 校验失败时把错误塞进 errors，不抛业务异常。 */
    void validate(OrderContext ctx, List<String> errors);

    String name();
}
