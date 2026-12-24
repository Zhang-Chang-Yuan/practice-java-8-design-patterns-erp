package erp.visitor.p1;

import java.util.List;

/** 加分项：新增 HTML 导出访问者，不需要修改任何元素类。 */
public class HtmlVisitor implements ElementVisitor {
    private final StringBuilder html = new StringBuilder();

    public void visit(TextBlock e) {
        html.append("<p class=\"text\" data-name=\"")
                .append(escape(e.getName())).append("\">")
                .append(escape(e.getContent())).append("</p>\n");
    }

    public void visit(TableElement e) {
        html.append("<table data-name=\"").append(escape(e.getName()))
                .append("\" data-rows=\"").append(e.getRows())
                .append("\" data-cols=\"").append(e.getCols()).append("\"></table>\n");
    }

    public void visit(ChartElement e) {
        List<String> series = e.getSeries();
        html.append("<div class=\"chart\" data-name=\"")
                .append(escape(e.getName())).append("\" data-series=\"")
                .append(escape(join(series))).append("\"></div>\n");
    }

    public String html() {
        return html.toString();
    }

    private static String join(List<String> values) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < values.size(); i++) {
            if (i > 0) {
                sb.append(',');
            }
            sb.append(values.get(i));
        }
        return sb.toString();
    }

    private static String escape(String value) {
        return value.replace("&", "&amp;").replace("<", "&lt;")
                .replace(">", "&gt;").replace("\"", "&quot;");
    }
}
