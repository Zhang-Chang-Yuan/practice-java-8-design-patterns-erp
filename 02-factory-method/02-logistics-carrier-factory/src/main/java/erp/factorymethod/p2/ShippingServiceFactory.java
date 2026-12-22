package erp.factorymethod.p2;

import java.util.*;
import java.util.function.*;

/**
 * 承运商服务工厂（注册表实现）
 */
public class ShippingServiceFactory {
    private static final Map<String, Supplier<ShippingService>> REGISTRY = new LinkedHashMap<String, Supplier<ShippingService>>();

    public static void register(String code, Supplier<ShippingService> supplier) {
        // TODO: 注册，重复注册要么覆盖要么抛异常（注释说明）
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public static ShippingService create(String carrierCode) {
        // TODO: 查表创建；未知编码抛 IllegalArgumentException 并拼接已支持编码
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public static Set<String> supported() {
        // TODO: 返回已注册编码集合
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }
}
