package erp.builder.p3;

/**
 * 月结配方（Director）
 */
public class MonthEndDirector {
    public MonthEndJob standardJob() {
        // TODO: 六个步骤全量
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public MonthEndJob liteJob() {
        // TODO: 只要结转成本 + 出报表（注意锁账要不要加，自己定并注释）
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public MonthEndJob withRevaluation() {
        // TODO: 标准配方 + 外币重估，插在生成凭证之前
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }
}
