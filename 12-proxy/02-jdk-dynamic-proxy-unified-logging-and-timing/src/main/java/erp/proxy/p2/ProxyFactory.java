package erp.proxy.p2;

import java.lang.reflect.Proxy;
import java.util.Map;

/**
 * JDK 动态代理工厂。
 *
 * <p>JDK 动态代理只能代理接口：目标对象必须实现 iface，生成类继承 Proxy 并实现 iface。
 * 若要代理没有接口的类，需要 CGLIB/ByteBuddy 这类通过继承生成子类的方案；那属于
 * 第三方库，本练习不使用。</p>
 */
public class ProxyFactory {
    public static <T> T create(Object target, Class<T> iface, UserContext user,
                               Map<String, String[]> methodRoles) {
        if (target == null) {
            throw new IllegalArgumentException("target 不能为空");
        }
        if (iface == null || !iface.isInterface()) {
            throw new IllegalArgumentException("iface 必须是接口: " + iface);
        }
        if (user == null) {
            throw new IllegalArgumentException("user 不能为空");
        }
        if (!iface.isInstance(target)) {
            throw new IllegalArgumentException("target [" + target.getClass().getName()
                    + "] 未实现接口 [" + iface.getName() + "]");
        }
        ClassLoader loader = iface.getClassLoader();
        if (loader == null) {
            loader = target.getClass().getClassLoader();
        }
        Object proxy = Proxy.newProxyInstance(loader, new Class<?>[]{iface},
                new ServiceInvocationHandler(target, user, methodRoles));
        return iface.cast(proxy);
    }
}
