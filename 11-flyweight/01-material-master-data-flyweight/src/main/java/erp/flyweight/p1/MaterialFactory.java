package erp.flyweight.p1;

import java.util.*;

/**
 * 物料享元工厂
 */
public class MaterialFactory {
    private final Map<String, MaterialFlyweight> cache = new HashMap<String, MaterialFlyweight>();
    private int hit;
    private int miss;

    public MaterialFlyweight get(String code) {
        // TODO: 缓存命中计数；未命中时从内置数据表创建并放入缓存
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public int cacheSize() {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public double hitRate() {
        // TODO: hit/(hit+miss)，除零返回 0
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }
}
