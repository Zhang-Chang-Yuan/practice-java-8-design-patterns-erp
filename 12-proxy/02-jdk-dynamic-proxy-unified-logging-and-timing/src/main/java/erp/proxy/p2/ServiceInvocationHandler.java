package erp.proxy.p2;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/**
 * 通用调用处理器：权限校验 + 入口日志 + 耗时统计 + 慢调用告警 + 异常原样抛出。
 */
public class ServiceInvocationHandler implements InvocationHandler {
    private static final long SLOW_MS = 200L;

    private final Object target;
    private final UserContext user;
    private final Map<String, String[]> methodRoles;

    public ServiceInvocationHandler(Object target, UserContext user,
                                    Map<String, String[]> methodRoles) {
        if (target == null) {
            throw new IllegalArgumentException("target 不能为空");
        }
        if (user == null) {
            throw new IllegalArgumentException("user 不能为空");
        }
        this.target = target;
        this.user = user;
        Map<String, String[]> copy = new HashMap<String, String[]>();
        if (methodRoles != null) {
            for (Map.Entry<String, String[]> entry : methodRoles.entrySet()) {
                copy.put(entry.getKey(), entry.getValue() == null
                        ? new String[0] : entry.getValue().clone());
            }
        }
        this.methodRoles = Collections.unmodifiableMap(copy);
    }

    public Object invoke(Object proxy, Method method, Object[] args) throws Throwable {
        if (method.getDeclaringClass() == Object.class) {
            return invokeObjectMethod(proxy, method, args);
        }
        String methodName = method.getName();
        if (methodRoles.containsKey(methodName)) {
            String[] allowed = methodRoles.get(methodName);
            boolean permitted = false;
            for (String role : allowed) {
                if (user.hasRole(role)) {
                    permitted = true;
                    break;
                }
            }
            if (!permitted) {
                String message = "用户 [" + user.getUserId() + "] 无权调用方法 ["
                        + methodName + "]，需要角色 " + Arrays.toString(allowed);
                System.out.println("[PROXY-DENIED] " + message);
                throw new AccessDeniedException(message);
            }
        }

        String argsText = args == null ? "[]" : Arrays.toString(args);
        System.out.println("[PROXY] user=" + user.getUserId() + ", method=" + methodName
                + ", args=" + argsText);
        long start = System.nanoTime();
        try {
            Object result = method.invoke(target, args);
            long elapsedMs = TimeUnit.NANOSECONDS.toMillis(System.nanoTime() - start);
            System.out.println("[PROXY] method=" + methodName + ", elapsed=" + elapsedMs
                    + "ms, result=" + result);
            if (elapsedMs > SLOW_MS) {
                System.out.println("[SLOW] method=" + methodName + ", elapsed=" + elapsedMs
                        + "ms (> " + SLOW_MS + "ms)");
            }
            return result;
        } catch (InvocationTargetException e) {
            long elapsedMs = TimeUnit.NANOSECONDS.toMillis(System.nanoTime() - start);
            Throwable cause = e.getTargetException();
            System.out.println("[PROXY-ERROR] method=" + methodName + ", elapsed=" + elapsedMs
                    + "ms, exception=" + cause.getClass().getName() + ": " + cause.getMessage());
            // 必须抛 cause，而不是 InvocationTargetException，否则会被包成 UndeclaredThrowableException
            throw cause;
        } catch (IllegalAccessException e) {
            throw new IllegalStateException("无法访问目标方法: " + methodName, e);
        }
    }

    private Object invokeObjectMethod(Object proxy, Method method, Object[] args) {
        if ("toString".equals(method.getName())) {
            return "DynamicProxy(" + target + ")";
        }
        if ("hashCode".equals(method.getName())) {
            return Integer.valueOf(System.identityHashCode(proxy));
        }
        if ("equals".equals(method.getName())) {
            return Boolean.valueOf(args != null && args.length == 1 && proxy == args[0]);
        }
        throw new IllegalStateException("未支持的 Object 方法: " + method.getName());
    }
}
