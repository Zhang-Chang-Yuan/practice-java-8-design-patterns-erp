package erp.state.p3;

/** 转换后动作策略。 */
public interface Action {
    void execute(TransitionContext ctx);
}
