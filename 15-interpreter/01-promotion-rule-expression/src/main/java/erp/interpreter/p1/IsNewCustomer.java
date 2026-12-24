package erp.interpreter.p1;

/** 是否新客。 */
public class IsNewCustomer implements Expression {
    public boolean interpret(Condition ctx) {
        return ctx != null && ctx.isNewCustomer();
    }

    public String toString() {
        return "新客";
    }
}
