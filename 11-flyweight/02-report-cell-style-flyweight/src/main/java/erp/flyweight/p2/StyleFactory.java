package erp.flyweight.p2;

import java.util.HashMap;
import java.util.Map;

/** 样式享元工厂：用 CellStyle 的值相等性作缓存 key。 */
public class StyleFactory {
    private final Map<CellStyle, CellStyle> pool = new HashMap<CellStyle, CellStyle>();
    private int missCount;

    public synchronized CellStyle get(String font, String border, String bgColor, String align) {
        CellStyle candidate = new CellStyle(font, border, bgColor, align);
        CellStyle existing = pool.get(candidate);
        if (existing != null) {
            return existing;
        }
        pool.put(candidate, candidate);
        missCount++;
        return candidate;
    }

    public synchronized int poolSize() {
        return pool.size();
    }

    public synchronized int missCount() {
        return missCount;
    }
}
