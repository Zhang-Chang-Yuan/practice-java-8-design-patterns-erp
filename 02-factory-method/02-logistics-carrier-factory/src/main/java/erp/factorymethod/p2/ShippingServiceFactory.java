package erp.factorymethod.p2;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.function.Supplier;

/**
 * 承运商服务工厂（注册表实现）。
 *
 * <p>使用 LinkedHashMap 保持注册顺序，工厂内部不出现承运商 if/switch。
 * 每次 create 都调用 Supplier 返回新实例：当前服务无状态，这样可避免将来
 * 某个实现引入缓存/计数器时污染其他调用方。若服务改为重量级有状态对象，
 * 应改为由 Supplier 自行决定是否返回单例。</p>
 */
public class ShippingServiceFactory {
    private static final Map<String, Supplier<ShippingService>> REGISTRY =
            new LinkedHashMap<String, Supplier<ShippingService>>();

    static {
        REGISTRY.put("SF", SfShippingService::new);
        REGISTRY.put("JD", JdShippingService::new);
    }

    private ShippingServiceFactory() {
    }

    /**
     * 注册承运商实现。重复编码采用“后注册覆盖先注册”，便于配置覆盖与测试替换。
     */
    public static void register(String code, Supplier<ShippingService> supplier) {
        if (code == null || code.trim().isEmpty()) {
            throw new IllegalArgumentException("承运商编码不能为空");
        }
        if (supplier == null) {
            throw new IllegalArgumentException("承运商 Supplier 不能为空");
        }
        synchronized (REGISTRY) {
            REGISTRY.put(normalize(code), supplier);
        }
    }

    /**
     * 按编码创建服务；每次调用返回 Supplier 提供的新实例。
     */
    public static ShippingService create(String carrierCode) {
        if (carrierCode == null || carrierCode.trim().isEmpty()) {
            throw new IllegalArgumentException("承运商编码不能为空");
        }
        String code = normalize(carrierCode);
        Supplier<ShippingService> supplier;
        synchronized (REGISTRY) {
            supplier = REGISTRY.get(code);
            if (supplier == null) {
                throw new IllegalArgumentException("不支持的承运商编码 [" + carrierCode
                        + "]，当前已支持: " + REGISTRY.keySet());
            }
        }
        ShippingService service = supplier.get();
        if (service == null) {
            throw new IllegalStateException("承运商 [" + code + "] 的 Supplier 返回了 null");
        }
        return service;
    }

    /**
     * 返回当前已注册编码的只读快照，顺序与注册顺序一致。
     */
    public static Set<String> supported() {
        synchronized (REGISTRY) {
            return Collections.unmodifiableSet(new LinkedHashSet<String>(REGISTRY.keySet()));
        }
    }

    private static String normalize(String code) {
        return code.trim().toUpperCase(Locale.ROOT);
    }
}
