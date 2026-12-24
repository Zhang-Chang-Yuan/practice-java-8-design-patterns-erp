package erp.visitor.p1;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** 图表元素。 */
public class ChartElement implements ReportElement {
    private final String name;
    private final List<String> series = new ArrayList<String>();

    public ChartElement(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("name 不能为空");
        }
        this.name = name.trim();
    }

    public void accept(ElementVisitor v) {
        v.visit(this);
    }

    public ChartElement addSeries(String s) {
        if (s == null || s.trim().isEmpty()) {
            throw new IllegalArgumentException("series 不能为空");
        }
        series.add(s.trim());
        return this;
    }

    public List<String> getSeries() {
        return Collections.unmodifiableList(new ArrayList<String>(series));
    }

    public String getName() {
        return name;
    }
}
