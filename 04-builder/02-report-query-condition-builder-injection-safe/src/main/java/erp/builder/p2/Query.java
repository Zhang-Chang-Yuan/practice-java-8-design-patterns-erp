package erp.builder.p2;

import java.util.*;

/**
 * 查询对象（SQL + 参数）
 */
public final class Query {
    private final String sql;
    private final List<Object> params;

    public Query(String sql, List<Object> params) {
        // TODO: 赋值并做防御性拷贝
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public String getSql() {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public List<Object> getParams() {
        // TODO: 返回 Collections.unmodifiableList
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public String toString() {
        // TODO: 打印 sql 与 params，便于对照
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }
}
