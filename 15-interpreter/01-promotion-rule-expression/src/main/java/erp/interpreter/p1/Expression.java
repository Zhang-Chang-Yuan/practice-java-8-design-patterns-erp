package erp.interpreter.p1;

/**
 * 表达式
 */
public interface Expression {
    /** TODO: 解释 */
    boolean interpret(Condition ctx);

    /** TODO: 规则的可读形式 */
    String toString();
}
