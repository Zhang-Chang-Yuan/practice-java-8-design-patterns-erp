package erp.bridge.p1;

import java.util.List;

/**
 * 报表抽象（抽象化角色），组合输出格式实现化接口。
 * 两个维度独立变化：报表子类决定“写什么”，Renderer 决定“怎么输出”。
 */
public abstract class Report {
    private ReportRenderer renderer;

    public Report(ReportRenderer renderer) {
        if (renderer == null) {
            throw new IllegalArgumentException("ReportRenderer 不能为空");
        }
        this.renderer = renderer;
    }

    public void setRenderer(ReportRenderer renderer) {
        if (renderer == null) {
            throw new IllegalArgumentException("ReportRenderer 不能为空");
        }
        this.renderer = renderer;
    }

    /** 固定输出流程；不出现任何具体渲染器分支。 */
    public final String output() {
        String title = title();
        List<String[]> rows = loadData();
        if (title == null || rows == null) {
            throw new IllegalStateException("报表 title/loadData 不能返回 null");
        }
        return renderer.render(title, rows);
    }

    public String currentFormat() {
        return renderer.format();
    }

    protected abstract String title();

    protected abstract List<String[]> loadData();
}
