package erp.proxy.p2;

import java.util.*;
import java.lang.reflect.*;
import java.util.function.*;

/**
 * 代理工厂
 */
public class ProxyFactory {
    public static <T> T create(T target, Class<T> iface, UserContext user, Map<String, String[]> methodRoles) {
        // TODO: Proxy.newProxyInstance，返回强转后的代理；参数校验：target 必须实现 iface
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }
}
