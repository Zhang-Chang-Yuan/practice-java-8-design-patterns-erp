package erp.proxy.p2;

import java.util.HashMap;
import java.util.Map;

/** JDK 动态代理统一日志与耗时验收演示。 */
public class Demo {
    public static void main(String[] args) {
        UserContext analyst = new UserContext("analyst01", "REPORT_VIEWER", "STOCK_VIEWER");
        Map<String, String[]> methodRoles = new HashMap<String, String[]>();
        methodRoles.put("buildReport", new String[]{"REPORT_VIEWER"});
        methodRoles.put("refresh", new String[]{"ADMIN"});
        methodRoles.put("queryStock", new String[]{"STOCK_VIEWER"});

        ReportServiceImpl realReport = new ReportServiceImpl();
        StockQueryServiceImpl realStock = new StockQueryServiceImpl();
        ReportService reportProxy = ProxyFactory.create(
                realReport, ReportService.class, analyst, methodRoles);
        StockQueryService stockProxy = ProxyFactory.create(
                realStock, StockQueryService.class, analyst, methodRoles);

        // 同一个 handler 代理两个不同接口，日志格式一致
        int stock = stockProxy.queryStock("M001");
        check(stock == 100 && realStock.getCalls() == 1, "库存代理调用应到达真实对象");
        String report = reportProxy.buildReport("2026-12");
        check(report.contains("2026-12") && realReport.getBuildCalls() == 1,
                "报表代理应返回真实结果");

        // 无权限方法被拒，真实方法未执行
        try {
            reportProxy.refresh();
            throw new AssertionError("无 ADMIN 角色调用 refresh 应被拒");
        } catch (AccessDeniedException expected) {
            check(expected.getMessage().contains("analyst01")
                            && expected.getMessage().contains("ADMIN"),
                    "拒绝消息应包含 userId 与所需角色");
            check(realReport.getRefreshCalls() == 0, "被拒方法不得调用真实实现");
            System.out.println("[PASS] 无权限方法被拒且真实方法未调用: " + expected.getMessage());
        }

        // 真实方法抛异常：代理打印后原样抛 IllegalStateException，不能包成 UndeclaredThrowableException
        try {
            reportProxy.buildReport("FAIL");
            throw new AssertionError("真实方法应抛 IllegalStateException");
        } catch (IllegalStateException expected) {
            check(expected.getMessage().contains("FAIL"), "应原样抛出真实异常");
            check(expected.getClass() == IllegalStateException.class,
                    "不能包装成其他异常类型");
            System.out.println("[PASS] 真实异常原样抛出: " + expected.getMessage());
        }

        // 目标不实现接口 / 非接口参数校验
        try {
            ProxyFactory.create("not-a-report", ReportService.class, analyst, methodRoles);
            throw new AssertionError("目标未实现接口应抛 IllegalArgumentException");
        } catch (IllegalArgumentException expected) {
            check(expected.getMessage().contains("未实现接口"), "异常信息应说明未实现接口");
        }
        try {
            ProxyFactory.create(realReport, String.class, analyst, methodRoles);
            throw new AssertionError("非接口 iface 应抛 IllegalArgumentException");
        } catch (IllegalArgumentException expected) {
            check(expected.getMessage().contains("接口"), "异常信息应说明 iface 必须是接口");
        }

        System.out.println("[PASS] 12-2 JDK 动态代理全部验收项通过");
    }

    private static void check(boolean condition, String message) {
        if (!condition) {
            throw new AssertionError(message);
        }
    }
}
