package erp.abstractfactory.p1;

/** PDF 图表实现：用 + 号绘制横向折线示意。 */
public class PdfChart implements Chart {
    public void draw(String title, int[] series) {
        if (title == null) {
            throw new IllegalArgumentException("图表标题不能为空");
        }
        if (series == null) {
            throw new IllegalArgumentException("series 不能为空");
        }
        System.out.println("[PDF-CHART] " + title + " （矢量示意）");
        for (int i = 0; i < series.length; i++) {
            int value = series[i];
            System.out.println("  Point " + (i + 1) + " [" + value + "]: "
                    + repeat('+', Math.max(0, Math.min(value, 40))));
        }
    }

    private static String repeat(char c, int count) {
        StringBuilder sb = new StringBuilder(count);
        for (int i = 0; i < count; i++) {
            sb.append(c);
        }
        return sb.toString();
    }
}
