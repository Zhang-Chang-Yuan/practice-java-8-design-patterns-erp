package erp.flyweight.p2;

import java.util.*;

/**
 * 单元格样式（值对象，可共享）
 */
public final class CellStyle {
    private final String font;
    private final String border;
    private final String bgColor;
    private final String align;

    public CellStyle(String font, String border, String bgColor, String align) {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public boolean equals(Object o) {
        // TODO: 四个字段全等才相等
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public int hashCode() {
        // TODO: 用 Objects.hash 或 31 累乘
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public String toString() {
        // TODO: 返回样式签名，如 Arial|thin|#FFF|center
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }
}
