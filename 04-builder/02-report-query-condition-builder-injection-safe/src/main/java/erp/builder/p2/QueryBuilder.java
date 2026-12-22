package erp.builder.p2;

import java.util.*;

/**
 * 查询条件构建器
 */
public class QueryBuilder {
    private final String table;
    private final List<String> conditions = new ArrayList<String>();
    private final List<Object> params = new ArrayList<Object>();
    private String columns = "*";
    private String orderBy;
    private Integer limit;

    public QueryBuilder(String table) {
        // TODO: 表名白名单校验（只允许字母下划线），防止表名注入
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public QueryBuilder select(String columns) {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public QueryBuilder eq(String col, Object val) {
        // TODO: null 值要么忽略要么生成 is null（注释说明）
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public QueryBuilder ge(String col, Object val) {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public QueryBuilder le(String col, Object val) {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public QueryBuilder between(String col, Object from, Object to) {
        // TODO: 生成 col between ? and ?，两个参数都要入列
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public QueryBuilder in(String col, List<?> values) {
        // TODO: 空集合忽略；n 个值生成 n 个 ?
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public QueryBuilder like(String col, String keyword) {
        // TODO: 值里加 %，注意不要拼进 SQL
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public QueryBuilder orderBy(String col, boolean asc) {
        // TODO: 列名走白名单
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public QueryBuilder limit(int n) {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public Query build() {
        // TODO: 拼接 where/order/limit，返回 Query
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }
}
