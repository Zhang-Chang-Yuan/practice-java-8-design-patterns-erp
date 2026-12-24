package erp.flyweight.p2;

import java.util.Objects;

/** 单元格样式（不可变值对象，可作为享元缓存 key）。 */
public final class CellStyle {
    private final String font;
    private final String border;
    private final String bgColor;
    private final String align;

    public CellStyle(String font, String border, String bgColor, String align) {
        if (font == null || border == null || bgColor == null || align == null) {
            throw new IllegalArgumentException("样式字段不能为空");
        }
        this.font = font.trim();
        this.border = border.trim();
        this.bgColor = bgColor.trim();
        this.align = align.trim();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof CellStyle)) {
            return false;
        }
        CellStyle other = (CellStyle) o;
        return font.equals(other.font) && border.equals(other.border)
                && bgColor.equals(other.bgColor) && align.equals(other.align);
    }

    @Override
    public int hashCode() {
        return Objects.hash(font, border, bgColor, align);
    }

    @Override
    public String toString() {
        return font + "|" + border + "|" + bgColor + "|" + align;
    }
}
