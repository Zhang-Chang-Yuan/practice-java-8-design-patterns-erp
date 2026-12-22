package erp.bridge.p1;

import java.util.*;

/**
 * 报表抽象（持有 renderer）
 */
public abstract class Report {
    private ReportRenderer renderer;

    public Report(ReportRenderer renderer) {
        // TODO: 注入渲染器
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public void setRenderer(ReportRenderer renderer) {
        // TODO: 运行期切换
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public String output() {
        // TODO: 取 title() 与 loadData()，交给 renderer.render，不要在这里判断格式
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    /** TODO: 报表标题 */
    protected abstract String title();

    /** TODO: 报表数据（列名 + 行） */
    protected abstract List<String[]> loadData();
}
