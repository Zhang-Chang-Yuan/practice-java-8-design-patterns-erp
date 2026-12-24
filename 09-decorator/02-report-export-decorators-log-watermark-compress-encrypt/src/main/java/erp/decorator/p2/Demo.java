package erp.decorator.p2;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.Base64;
import java.util.zip.GZIPInputStream;

/** 报表导出装饰器链验收演示。 */
public class Demo {
    public static void main(String[] args) throws Exception {
        ReportData data = new ReportData("2026年12月应收账龄表");
        data.addRow("客户", "金额");
        data.addRow("华东机械", "150000.00");
        data.addRow("华南电子", "100000.50");

        byte[] plainBytes = new PlainTextExporter().export(data);
        String plainText = new String(plainBytes, StandardCharsets.UTF_8);

        // 正确顺序：Plain -> Watermark -> Gzip -> Encrypt
        ReportExporter correct = new EncryptExporter(
                new CompressExporter(new WatermarkExporter(new PlainTextExporter())));
        byte[] correctBytes = correct.export(data);
        check("Plain -> Watermark -> Gzip -> Encrypt".equals(correct.describe()),
                "正确链路描述不一致: " + correct.describe());

        byte[] decrypted = decrypt(correctBytes);
        byte[] decompressed = gunzip(decrypted);
        String watermarkedText = new String(decompressed, StandardCharsets.UTF_8);
        check(watermarkedText.replace("【内部资料】", "").equals(plainText),
                "解密解压并去掉水印后应与原始纯文本一致");
        check(count(watermarkedText, "【内部资料】") == 4,
                "标题 + 3 行内容应各有一处水印");
        System.out.println("[PASS] 正确顺序 round-trip 内容一致，链路=" + correct.describe());
        System.out.println("水印还原文本:\n" + watermarkedText);

        // 错误顺序：Plain -> Encrypt -> Watermark，水印加在密文外层
        ReportExporter wrong = new WatermarkExporter(
                new EncryptExporter(new PlainTextExporter()));
        byte[] wrongBytes = wrong.export(data);
        check("Plain -> Encrypt -> Watermark".equals(wrong.describe()),
                "错误链路描述不一致: " + wrong.describe());
        String wrongText = new String(wrongBytes, StandardCharsets.UTF_8);
        check(wrongText.contains("【内部资料】"), "错误顺序下水印应加在密文上");
        try {
            decrypt(wrongBytes);
            throw new AssertionError("水印加在密文外层后，正常解密应失败");
        } catch (IllegalArgumentException expected) {
            System.out.println("[PASS] 错误顺序导致密文无法正常解密: " + expected.getMessage());
        }
        System.out.println("[说明] Encrypt 后再加 Watermark，水印修改的是 Base64 密文文本，"
                + "既不是可读水印，也破坏了密文完整性；所以 Watermark 必须在 Encrypt 之前。");

        // 日志字节数验证：放在压缩内/外看到真实长度不同
        LoggingExporter innerLog = new LoggingExporter(new PlainTextExporter());
        byte[] raw = innerLog.export(data);
        check(innerLog.getLastBytes() == raw.length, "压缩前日志字节数应为明文真实长度");

        LoggingExporter outerLog = new LoggingExporter(
                new CompressExporter(new PlainTextExporter()));
        byte[] gzip = outerLog.export(data);
        check(outerLog.getLastBytes() == gzip.length, "压缩后日志字节数应为压缩结果真实长度");
        check(raw.length != gzip.length, "压缩前后长度应不同");
        System.out.println("[PASS] Logging 字节数: 压缩前=" + innerLog.getLastBytes()
                + "，压缩后=" + outerLog.getLastBytes());

        try {
            new WatermarkExporter(null);
            throw new AssertionError("null delegate 应抛 IllegalArgumentException");
        } catch (IllegalArgumentException expected) {
            // 预期
        }
        try {
            new PlainTextExporter().export(null);
            throw new AssertionError("null data 应抛 IllegalArgumentException");
        } catch (IllegalArgumentException expected) {
            // 预期
        }
        System.out.println("[PASS] 09-2 报表导出装饰器链全部验收项通过");
    }

    private static byte[] decrypt(byte[] bytes) {
        byte[] decoded = Base64.getDecoder().decode(bytes);
        byte[] plain = new byte[decoded.length];
        for (int i = 0; i < decoded.length; i++) {
            plain[i] = (byte) (decoded[i] ^ 0x5A);
        }
        return plain;
    }

    private static byte[] gunzip(byte[] bytes) throws IOException {
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        try (GZIPInputStream in = new GZIPInputStream(new ByteArrayInputStream(bytes))) {
            byte[] buffer = new byte[1024];
            int len;
            while ((len = in.read(buffer)) >= 0) {
                out.write(buffer, 0, len);
            }
        }
        return out.toByteArray();
    }

    private static int count(String text, String token) {
        int count = 0;
        int index = 0;
        while ((index = text.indexOf(token, index)) >= 0) {
            count++;
            index += token.length();
        }
        return count;
    }

    private static void check(boolean condition, String message) {
        if (!condition) {
            throw new AssertionError(message);
        }
    }
}
