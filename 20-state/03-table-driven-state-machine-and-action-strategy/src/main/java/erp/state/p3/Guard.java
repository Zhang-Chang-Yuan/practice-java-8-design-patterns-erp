package erp.state.p3;

/** 转换前置校验。 */
public interface Guard {
    boolean test(TransitionContext ctx);
}
