package erp.flyweight.p2;

import java.util.*;

/**
 * 样式工厂
 */
public class StyleFactory {
    private final Map<CellStyle, CellStyle> pool = new HashMap<CellStyle, CellStyle>();
    private int missCount;

    public CellStyle get(String font, String border, String bgColor, String align) {
        // TODO: 用 map.get(new CellStyle(...)) 探测，没有才 put
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public int poolSize() {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public int missCount() {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }
}
