package erp.template.p1;

import java.lang.reflect.Modifier;
import java.nio.file.Path;
import java.nio.file.Paths;

/** 主数据导入流程验收演示。 */
public class Demo {
    public static void main(String[] args) {
        MaterialImporter material = new MaterialImporter();
        ImportResult mr = material.importFile(Paths.get("data/material.csv"));
        check(mr.getSuccess() == 2 && mr.getFailed() == 1,
                "物料导入应 2 成功 1 失败，实际=" + mr);
        check("validate".equals(mr.getFailedStep()),
                "物料存在非法行且 skipInvalidRows=false，failedStep 应为 validate");
        check(mr.getErrors().toString().contains("第4行")
                        && mr.getErrors().toString().contains("物料编码"),
                "物料失败明细应含行号与原因: " + mr.getErrors());
        check(mr.getCostMs() >= 0, "结果应包含耗时");
        System.out.println("物料: " + mr);

        CustomerImporter customer = new CustomerImporter();
        ImportResult cr = customer.importFile(Paths.get("data/customer.csv"));
        check(cr.getSuccess() == 1 && cr.getFailed() == 1,
                "客户导入应 1 成功 1 失败，实际=" + cr);
        check(cr.getErrors().toString().contains("信用额度")
                        && cr.getErrors().toString().contains("第3行"),
                "客户失败明细应含行号与负额度原因: " + cr.getErrors());
        System.out.println("客户: " + cr);

        PriceImporter price = new PriceImporter();
        ImportResult pr = price.importFile(Paths.get("data/price.csv"));
        check(pr.getSuccess() == 2 && pr.getFailed() == 1,
                "价格导入应 2 成功 1 失败，实际=" + pr);
        check(pr.getFailedStep() == null,
                "skipInvalidRows=true 时非法行不应让整批失败: " + pr);
        check(pr.getErrors().toString().contains("价格必须为正数"),
                "价格失败原因应保留: " + pr.getErrors());
        check(price.skipInvalidRows(), "价格导入 skipInvalidRows 应为 true");
        check(!material.skipInvalidRows(), "物料导入 skipInvalidRows 默认应为 false");
        System.out.println("价格: " + pr);
        System.out.println("[PASS] 价格导入跳过 M002 后仍处理了后续 M003（2 成功 1 失败）");

        // 模板方法必须 final，子类不能改流程
        try {
            check(Modifier.isFinal(AbstractImporter.class
                            .getMethod("importFile", Path.class).getModifiers()),
                    "importFile 必须是 final");
        } catch (NoSuchMethodException e) {
            throw new AssertionError(e);
        }
        System.out.println("[PASS] importFile 为 final");

        // 异常交付：读取不存在文件时返回失败结果而不是抛出
        ImportResult missing = material.importFile(Paths.get("data/not-exists.csv"));
        check("read".equals(missing.getFailedStep()),
                "读取异常应记录 failedStep=read，实际=" + missing);
        check(missing.getFailureMessage() != null && !missing.getFailureMessage().isEmpty(),
                "异常结果应保留原因");
        System.out.println("读取异常结果: " + missing);
        System.out.println("[PASS] 22-1 主数据导入流程全部验收项通过");
    }

    private static void check(boolean condition, String message) {
        if (!condition) {
            throw new AssertionError(message);
        }
    }
}
