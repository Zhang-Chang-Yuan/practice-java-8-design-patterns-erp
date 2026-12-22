package erp.state.p3;

/**
 * 转换前置校验
 */
public interface Guard {
    /** TODO: 是否允许转换 */
    boolean test(TransitionContext ctx);
}
