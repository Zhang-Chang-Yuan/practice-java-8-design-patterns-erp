package erp.builder.p2;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** 查询对象（不可变 SQL + 参数列表）。 */
public final class Query {
    private final String sql;
    private final List<Object> params;

    public Query(String sql, List<Object> params) {
        if (sql == null) {
            throw new IllegalArgumentException("sql 不能为空");
        }
        if (params == null) {
            throw new IllegalArgumentException("params 不能为空");
        }
        this.sql = sql;
        this.params = Collections.unmodifiableList(new ArrayList<Object>(params));
    }

    public String getSql() {
        return sql;
    }

    public List<Object> getParams() {
        return params;
    }

    @Override
    public String toString() {
        return "sql: " + sql + "\nparams: " + params;
    }
}
