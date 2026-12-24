package erp.interpreter.p1;

/** 规则表达式。 */
public interface Expression {
    boolean interpret(Condition ctx);

    String toString();
}
