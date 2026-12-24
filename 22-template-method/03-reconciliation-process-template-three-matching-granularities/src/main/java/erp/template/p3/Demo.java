package erp.template.p3;

import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.YearMonth;

/** 对账流程模板（三种匹配粒度）验收演示。 */
public class Demo {
    public static void main(String[] args) throws Exception {
        YearMonth period = YearMonth.of(2026, 12);

        ReconciliationReport byPo = new ByPoNoReconciler().run("SUP-PO", period);
        ReconciliationReport byItem = new ByItemReconciler().run("SUP-ITEM", period);
        ReconciliationReport byDate = new ByDateReconciler().run("SUP-DATE", period);

        System.out.println("按单号: " + byPo);
        System.out.println("按物料: " + byItem);
        System.out.println("按日期: " + byDate);

        check(byPo.diffCount() == 1, "按单号差异应为 1，实际=" + byPo.diffCount());
        check(byItem.diffCount() == 2, "按物料差异应为 2，实际=" + byItem.diffCount());
        check(byDate.diffCount() == 3, "按日期差异应为 3，实际=" + byDate.diffCount());
        check(byPo.diffCount() != byItem.diffCount()
                        && byItem.diffCount() != byDate.diffCount()
                        && byPo.diffCount() != byDate.diffCount(),
                "三种粒度差异条数应不同");

        check(!byItem.isFileGenerated(), "ByItemReconciler 不应生成差异单文件");
        check(byPo.isFileGenerated() && byDate.isFileGenerated(),
                "默认钩子应生成差异单文件");
        check(byPo.isNotified() && byItem.isNotified() && byDate.isNotified(),
                "默认钩子应通知");

        assertLogExists("SUP-PO", period, "diffCount=1");
        assertLogExists("SUP-ITEM", period, "diffCount=2");
        assertLogExists("SUP-DATE", period, "diffCount=3");
        System.out.println("[PASS] 三种粒度差异条数不同；ByItem fileGenerated=false");

        // match 抛异常时，finally 仍写 out/recon-*.log
        AbstractReconciler failing = new ByPoNoReconciler() {
            protected void match(ReconciliationReport report) {
                throw new IllegalStateException("模拟对账数据源异常");
            }
        };
        ReconciliationReport errorReport = failing.run("SUP-ERR", period);
        check(errorReport.getError() != null
                        && errorReport.getError().contains("模拟对账数据源异常"),
                "异常应被包装进报告: " + errorReport.getError());
        check(errorReport.diffCount() >= 1
                        && errorReport.getDiffs().toString().contains("执行异常"),
                "异常应作为差异说明写入报告: " + errorReport.getDiffs());
        Path errLog = assertLogExists("SUP-ERR", period, "模拟对账数据源异常");
        System.out.println("[PASS] match 异常时审计日志仍写入: " + errLog);

        // 钩子 needNotify=false 时 report.notified=false
        ReconciliationReport silent = new ByItemReconciler() {
            protected boolean needNotify() {
                return false;
            }
        }.run("SUP-SILENT", period);
        check(!silent.isNotified(), "needNotify=false 时报告 notified 应为 false");
        check(!silent.isFileGenerated(), "ByItem 子类仍不生成差异单");
        System.out.println("[PASS] needNotify 钩子生效，报告 notified=" + silent.isNotified()
                + ", fileGenerated=" + silent.isFileGenerated());

        // run 必须 final
        Method runMethod = AbstractReconciler.class
                .getMethod("run", String.class, YearMonth.class);
        check(Modifier.isFinal(runMethod.getModifiers()), "run 必须是 final");
        System.out.println("[PASS] 22-3 对账流程模板全部验收项通过");
    }

    private static Path assertLogExists(String supplier, YearMonth period, String expectedText)
            throws Exception {
        Path file = Paths.get("out", "recon-" + supplier + "-" + period + ".log");
        check(Files.exists(file), "审计日志应存在: " + file);
        String content = new String(Files.readAllBytes(file), StandardCharsets.UTF_8);
        check(content.contains(expectedText),
                "审计日志应包含 [" + expectedText + "]，实际内容=" + content);
        return file;
    }

    private static void check(boolean condition, String message) {
        if (!condition) {
            throw new AssertionError(message);
        }
    }
}
