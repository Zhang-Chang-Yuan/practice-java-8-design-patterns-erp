package erp.bridge.p3;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;

/** 单据打印：类型 x 打印机/纸张桥接验收演示。 */
public class Demo {
    public static void main(String[] args) {
        Document[] documents = {
                new PickingList(),
                new PackingListDoc(),
                new ShippingLabel()
        };
        Printer[] printers = {
                new DotMatrixPrinter(),
                new PdfPrinter(),
                new ZplLabelPrinter()
        };

        int supported = 0;
        int unsupported = 0;
        for (Document document : documents) {
            for (Printer printer : printers) {
                try {
                    document.printTo(printer);
                    supported++;
                } catch (UnsupportedOperationException e) {
                    unsupported++;
                    System.out.println("[不支持] " + document.documentName()
                            + " x " + printer.name() + ": " + e.getMessage());
                }
            }
        }
        check(supported + unsupported == 9, "3x3 矩阵应覆盖 9 种组合");
        check(supported == 4 && unsupported == 5,
                "按题目纸张支持规则应为 4 个合法组合、5 个非法组合，实际="
                        + supported + "/" + unsupported);

        // 单独验证非法组合异常信息（不让 Demo 的矩阵 try/catch 掩盖）
        try {
            new PackingListDoc().printTo(new DotMatrixPrinter());
            throw new AssertionError("装箱单 A4 不应能用只支持 A4_MULTI 的针式打印机");
        } catch (UnsupportedOperationException expected) {
            check(expected.getMessage().contains("装箱单")
                    && expected.getMessage().contains("针式打印机"),
                    "异常消息应含单据名与打印机名: " + expected.getMessage());
            System.out.println("[PASS] 非法组合异常信息: " + expected.getMessage());
        }

        // 验证 PaperType 无法实例化
        try {
            Constructor<PaperType> ctor = PaperType.class.getDeclaredConstructor();
            ctor.setAccessible(true);
            ctor.newInstance();
            throw new AssertionError("PaperType 不应能被实例化");
        } catch (InvocationTargetException expected) {
            check(expected.getCause() instanceof UnsupportedOperationException,
                    "PaperType 构造应抛 UnsupportedOperationException");
        } catch (ReflectiveOperationException e) {
            throw new AssertionError("反射检查 PaperType 失败: " + e);
        }

        check(PaperType.isValid(PaperType.A4)
                        && PaperType.isValid(PaperType.A4_MULTI)
                        && PaperType.isValid(PaperType.LABEL_100x150)
                        && !PaperType.isValid("A5"),
                "PaperType.isValid 应只识别三种已知纸张");
        System.out.println("[PASS] 07-3 单据打印桥接全部验收项通过（合法组合="
                + supported + "，非法组合=" + unsupported + "）");
    }

    private static void check(boolean condition, String message) {
        if (!condition) {
            throw new AssertionError(message);
        }
    }
}
