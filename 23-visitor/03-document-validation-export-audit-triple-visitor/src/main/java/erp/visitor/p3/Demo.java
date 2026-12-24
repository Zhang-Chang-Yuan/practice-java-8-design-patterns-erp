package erp.visitor.p3;

import java.io.StringReader;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import javax.xml.parsers.DocumentBuilderFactory;
import org.xml.sax.InputSource;

/** 单据校验/导出/审计三访问者验收演示。 */
public class Demo {
    public static void main(String[] args) throws Exception {
        List<DocumentPart> normalParts = Arrays.<DocumentPart>asList(
                new HeaderPart("SO-001", "华东机械"),
                new DetailPart().addAmount(new BigDecimal("100.00"))
                        .addAmount(new BigDecimal("200.00")),
                new TotalPart(new BigDecimal("300.00")),
                new NotePart("正常单据"));

        List<DocumentPart> mismatchParts = Arrays.<DocumentPart>asList(
                new HeaderPart("SO-002", "华南电子"),
                new DetailPart().addAmount(new BigDecimal("100.00"))
                        .addAmount(new BigDecimal("200.00")),
                new TotalPart(new BigDecimal("350.00")),
                new NotePart("合计对不上的单据"));

        testValidation(normalParts, mismatchParts);
        testXml(normalParts);
        testAudit(normalParts, mismatchParts);
        testJsonVisitor(normalParts);
        testAdditionalValidation();
        testElementStructureOnlyData();
        System.out.println("[PASS] 23-3 单据校验/导出/审计三访问者全部验收项通过");
    }

    private static void testValidation(List<DocumentPart> normal,
                                       List<DocumentPart> mismatch) {
        ValidationVisitor normalValidator = new ValidationVisitor();
        visitAll(normal, normalValidator);
        check(normalValidator.isValid() && normalValidator.getErrors().isEmpty(),
                "正常单据应通过校验: " + normalValidator.getErrors());

        // 反过来遍历，验证合计与明细比对不依赖访问顺序
        ValidationVisitor mismatchValidator = new ValidationVisitor();
        for (int i = mismatch.size() - 1; i >= 0; i--) {
            mismatch.get(i).accept(mismatchValidator);
        }
        List<String> errors = mismatchValidator.getErrors();
        check(!mismatchValidator.isValid(), "合计不等时应校验失败");
        check(errors.toString().contains("合计与明细不一致")
                        && errors.toString().contains("350.00")
                        && errors.toString().contains("300.00"),
                "校验错误应包含合计与明细合计: " + errors);
        System.out.println("[校验-正常] errors=" + normalValidator.getErrors());
        System.out.println("[校验-异常] errors=" + errors);
    }

    private static void testXml(List<DocumentPart> parts) throws Exception {
        XmlVisitor xmlVisitor = new XmlVisitor();
        xmlVisitor.visitAll(parts);
        String xml = xmlVisitor.xml();
        check(xml.startsWith("<document>") && xml.contains("<header docNo=\"SO-001\"")
                        && xml.contains("<details>") && xml.contains("<total>300.00</total>")
                        && xml.endsWith("</document>\n"),
                "XML 结构不正确: " + xml);
        // 用 JDK XML 解析器验证标签闭合
        org.w3c.dom.Document dom = DocumentBuilderFactory.newInstance()
                .newDocumentBuilder().parse(new InputSource(new StringReader(xml)));
        check("document".equals(dom.getDocumentElement().getNodeName()),
                "XML 应可被解析，根元素为 document");
        System.out.println("--- XML 导出 ---\n" + xml);
        System.out.println("[PASS] XML 输出可被标准解析器读入");
    }

    private static void testAudit(List<DocumentPart> normal,
                                  List<DocumentPart> mismatch) {
        AuditVisitor normalAudit = new AuditVisitor();
        visitAll(normal, normalAudit);
        check(normalAudit.getCount("表头") == 1 && normalAudit.getCount("明细") == 1
                        && normalAudit.getCount("合计") == 1 && normalAudit.getCount("附注") == 1,
                "四类元素数量应各为 1: " + normalAudit.summary());
        // 审计累计金额 = 明细 100+200 + 合计 300 = 600.00
        check(normalAudit.getAmount().compareTo(new BigDecimal("600.00")) == 0,
                "正常单据审计累计金额应为 600.00，实际=" + normalAudit.getAmount());
        System.out.println("[审计-正常] " + normalAudit.summary());

        AuditVisitor mismatchAudit = new AuditVisitor();
        visitAll(mismatch, mismatchAudit);
        check(mismatchAudit.getAmount().compareTo(new BigDecimal("650.00")) == 0,
                "异常单据审计累计金额应为 100+200+350=650.00，实际="
                        + mismatchAudit.getAmount());
        check(mismatchAudit.getCount("明细") == 1 && mismatchAudit.getCount("合计") == 1,
                "异常单据四类计数仍应正确");
        System.out.println("[审计-异常] " + mismatchAudit.summary());
    }

    private static void testJsonVisitor(List<DocumentPart> parts) {
        // 新增 JsonVisitor：元素类无任何改动
        JsonVisitor jsonVisitor = new JsonVisitor();
        visitAll(parts, jsonVisitor);
        String json = jsonVisitor.json();
        check(json.contains("\"docNo\":\"SO-001\"")
                        && json.contains("\"details\":[100.00,200.00]")
                        && json.contains("\"total\":300.00")
                        && json.contains("\"note\":\"正常单据\""),
                "JsonVisitor 输出不正确: " + json);
        System.out.println("[PASS] 新增 JsonVisitor 不改元素类: " + json);
        System.out.println("结论：新增导出 JSON 操作只需新增 1 个访问者类；"
                + "新增一种单据元素则需改 DocumentVisitor 接口及所有访问者实现。");
    }

    private static void testAdditionalValidation() {
        StringBuilder longNote = new StringBuilder();
        for (int i = 0; i < 201; i++) {
            longNote.append('字');
        }
        List<DocumentPart> badParts = Arrays.<DocumentPart>asList(
                new HeaderPart("", "客户X"),
                new DetailPart(),
                new TotalPart(BigDecimal.ZERO),
                new NotePart(longNote.toString()));
        ValidationVisitor visitor = new ValidationVisitor();
        visitAll(badParts, visitor);
        String all = visitor.getErrors().toString();
        check(all.contains("单号不能为空") && all.contains("明细不能为空")
                        && all.contains("附注超过 200 字"),
                "应同时捕获空单号/空明细/超长附注: " + all);
        System.out.println("[校验-边界] " + visitor.getErrors());
    }

    private static void testElementStructureOnlyData() throws Exception {
        // 元素类只应暴露数据与 accept，不提供 validate/export/audit 方法
        Class<?>[] elementClasses = {HeaderPart.class, DetailPart.class,
                TotalPart.class, NotePart.class};
        for (Class<?> clazz : elementClasses) {
            for (java.lang.reflect.Method method : clazz.getDeclaredMethods()) {
                check(!method.getName().startsWith("validate")
                                && !method.getName().startsWith("export")
                                && !method.getName().startsWith("audit"),
                        clazz.getSimpleName() + " 不应包含业务操作: " + method.getName());
            }
        }
        System.out.println("[PASS] 元素类无校验/导出/审计逻辑，操作全部在访问者");
    }

    private static void visitAll(List<DocumentPart> parts, DocumentVisitor visitor) {
        for (DocumentPart part : parts) {
            part.accept(visitor);
        }
    }

    private static void check(boolean condition, String message) {
        if (!condition) {
            throw new AssertionError(message);
        }
    }
}
