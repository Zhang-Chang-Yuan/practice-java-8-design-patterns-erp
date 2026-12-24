package erp.interpreter.p1;

/** 品类等于（忽略大小写）。 */
public class CategoryEquals implements Expression {
    private final String category;

    public CategoryEquals(String category) {
        if (category == null || category.trim().isEmpty()) {
            throw new IllegalArgumentException("category 不能为空");
        }
        this.category = category.trim();
    }

    public boolean interpret(Condition ctx) {
        return ctx != null && ctx.getCategory() != null
                && ctx.getCategory().equalsIgnoreCase(category);
    }

    public String toString() {
        return "(品类 = " + category + ")";
    }
}
