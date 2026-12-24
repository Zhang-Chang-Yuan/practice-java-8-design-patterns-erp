package erp.builder.p2;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/**
 * 防注入查询条件构建器。
 *
 * <p>所有用户值只通过 ? 占位符进入 params，绝不拼接进 SQL。表名、列名只允许
 * 字母/数字/下划线标识符；eq 的 null 值生成 is null 而非参数；in 空集合忽略该条件。</p>
 */
public class QueryBuilder {
    private static final String DEFAULT_ORDER_BY = "id desc";

    private final String table;
    private final List<String> conditions = new ArrayList<String>();
    private final List<Object> params = new ArrayList<Object>();
    private String columns = "*";
    private String orderBy;
    private Integer limit;

    public QueryBuilder(String table) {
        this.table = requireIdentifier(table, "table");
    }

    public QueryBuilder select(String columns) {
        if (columns == null || columns.trim().isEmpty()) {
            throw new IllegalArgumentException("columns 不能为空");
        }
        String[] parts = columns.split(",");
        StringBuilder normalized = new StringBuilder();
        for (int i = 0; i < parts.length; i++) {
            String col = parts[i].trim();
            if (!"*".equals(col)) {
                requireIdentifier(col, "columns");
            }
            if (i > 0) {
                normalized.append(", ");
            }
            normalized.append(col);
        }
        this.columns = normalized.toString();
        return this;
    }

    /** val 为 null 时生成 col is null（不产生占位符），避免生成 col = null。 */
    public QueryBuilder eq(String col, Object val) {
        String column = requireIdentifier(col, "col");
        if (val == null) {
            conditions.add(column + " is null");
        } else {
            addCondition(column + " = ?", val);
        }
        return this;
    }

    public QueryBuilder ge(String col, Object val) {
        if (val == null) {
            throw new IllegalArgumentException("ge 的值不能为空: " + col);
        }
        addCondition(requireIdentifier(col, "col") + " >= ?", val);
        return this;
    }

    public QueryBuilder le(String col, Object val) {
        if (val == null) {
            throw new IllegalArgumentException("le 的值不能为空: " + col);
        }
        addCondition(requireIdentifier(col, "col") + " <= ?", val);
        return this;
    }

    public QueryBuilder between(String col, Object from, Object to) {
        if (from == null || to == null) {
            throw new IllegalArgumentException("between 的上下界都不能为空");
        }
        addCondition(requireIdentifier(col, "col") + " between ? and ?", from, to);
        return this;
    }

    /** 空集合不生成非法 SQL in ()，直接忽略该条件。 */
    public QueryBuilder in(String col, List<?> values) {
        String column = requireIdentifier(col, "col");
        if (values == null || values.isEmpty()) {
            return this;
        }
        StringBuilder expr = new StringBuilder(column).append(" in (");
        for (int i = 0; i < values.size(); i++) {
            if (i > 0) {
                expr.append(", ");
            }
            expr.append('?');
        }
        expr.append(')');
        conditions.add(expr.toString());
        params.addAll(values);
        return this;
    }

    /** 通配符只放在参数值里，SQL 中只保留 like ?。 */
    public QueryBuilder like(String col, String keyword) {
        if (keyword == null) {
            throw new IllegalArgumentException("like 关键字不能为空");
        }
        addCondition(requireIdentifier(col, "col") + " like ?", "%" + keyword + "%");
        return this;
    }

    public QueryBuilder orderBy(String col, boolean asc) {
        String column = requireIdentifier(col, "orderBy");
        this.orderBy = column + (asc ? " asc" : " desc");
        return this;
    }

    public QueryBuilder limit(int n) {
        if (n < 0) {
            throw new IllegalArgumentException("limit 不能为负数: " + n);
        }
        this.limit = Integer.valueOf(n);
        return this;
    }

    public Query build() {
        StringBuilder sql = new StringBuilder();
        sql.append("select ").append(columns).append(" from ").append(table);
        if (!conditions.isEmpty()) {
            sql.append(" where ");
            for (int i = 0; i < conditions.size(); i++) {
                if (i > 0) {
                    sql.append(" and ");
                }
                sql.append(conditions.get(i));
            }
        }
        sql.append(" order by ").append(orderBy == null ? DEFAULT_ORDER_BY : orderBy);
        if (limit != null) {
            sql.append(" limit ").append(limit.intValue());
        }
        return new Query(sql.toString(), new ArrayList<Object>(params));
    }

    private void addCondition(String expression, Object... values) {
        conditions.add(expression);
        for (Object value : values) {
            params.add(value);
        }
    }

    private static String requireIdentifier(String raw, String field) {
        if (raw == null || raw.trim().isEmpty()) {
            throw new IllegalArgumentException(field + " 不能为空");
        }
        String value = raw.trim();
        if (!value.matches("[A-Za-z_][A-Za-z0-9_]*")) {
            throw new IllegalArgumentException(field + " 非法标识符: " + raw);
        }
        return value;
    }
}
