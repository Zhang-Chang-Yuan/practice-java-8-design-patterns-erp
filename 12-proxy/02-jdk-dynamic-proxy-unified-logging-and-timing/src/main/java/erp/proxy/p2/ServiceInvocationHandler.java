package erp.proxy.p2;

import java.util.*;
import java.lang.reflect.*;
import java.util.function.*;

/**
 * 通用调用处理器
 */
public class ServiceInvocationHandler implements InvocationHandler {
    private final Object target;
    private final UserContext user;
    private final Map<String, String[]> methodRoles;
    private static final long SLOW_MS = 200L;

    public ServiceInvocationHandler(Object target, UserContext user, Map<String, String[]> methodRoles) {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public Object invoke(Object proxy, Method method, Object[] args) throws Throwable {
        // TODO: 权限校验 -> 计时 -> 调 method.invoke(target, args) -> 打印耗时 -> 处理 InvocationTargetException
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }
}
