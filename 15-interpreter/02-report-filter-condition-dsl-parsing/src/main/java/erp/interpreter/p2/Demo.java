package erp.interpreter.p2;

import java.io.BufferedReader;
import java.io.IOException;
import java.math.BigDecimal;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** 报表过滤条件 DSL 解析验收演示。 */
public class Demo {
    public static void main(String[] args) throws Exception {
        List<Map<String, Object>> rows = loadOrders(Paths.get("data/orders.csv"));
        ConditionParser parser = new ConditionParser();

        Condition c1 = parser.parse("amount > 1000 and status in (PAID,SHIPPED)");
        List<Map<String, Object>> m1 = filter(rows, c1);
        printResult("条件1", c1, m1);
        check(orderNos(m1).equals(Arrays.asList("SO001", "SO003", "SO005")),
                "条件1应命中 SO001/SO003/SO005，实际=" + orderNos(m1));

        Condition c2 = parser.parse("(status = PAID or status = SHIPPED) and amount < 1000");
        List<Map<String, Object>> m2 = filter(rows, c2);
        printResult("条件2", c2, m2);
        check(orderNos(m2).equals(Arrays.asList("SO002")),
                "条件2应命中 SO002，实际=" + orderNos(m2));
        check(c2.toString().startsWith("((status = PAID OR status = SHIPPED) AND amount < 1000)"),
                "括号条件 toString 不正确: " + c2);

        Condition precedence = parser.parse("status = PAID or status = SHIPPED and amount < 1000");
        check("(status = PAID OR (status = SHIPPED AND amount < 1000))".equals(precedence.toString()),
                "AND 优先级应高于 OR，实际=" + precedence);
        List<Map<String, Object>> mPre = filter(rows, precedence);
        printResult("优先级(无括号)", precedence, mPre);
        check(orderNos(mPre).equals(Arrays.asList("SO001", "SO002", "SO003")),
                "优先级表达式命中结果不正确: " + orderNos(mPre));
        System.out.println("[PASS] AND 优先级高于 OR，括号能改变结合方式");

        Condition dateCond = parser.parse("date >= 2026-12-10");
        List<Map<String, Object>> mDate = filter(rows, dateCond);
        check(orderNos(mDate).equals(Arrays.asList("SO003", "SO004", "SO005")),
                "日期字符串比较应支持: " + orderNos(mDate));
        System.out.println("[PASS] 数值/字符串/ISO 日期比较: " + dateCond + " -> " + orderNos(mDate));

        testInvalidExpressions(parser);
        System.out.println("[PASS] 15-2 报表过滤条件 DSL 解析全部验收项通过");
    }

    private static List<Map<String, Object>> loadOrders(Path file) throws IOException {
        List<Map<String, Object>> result = new ArrayList<Map<String, Object>>();
        try (BufferedReader reader = Files.newBufferedReader(file, StandardCharsets.UTF_8)) {
            String header = reader.readLine();
            if (header == null) {
                throw new IllegalArgumentException("orders.csv 为空");
            }
            if (header.startsWith("\uFEFF")) {
                header = header.substring(1);
            }
            String[] columns = header.split(",", -1);
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.trim().isEmpty()) {
                    continue;
                }
                String[] values = line.split(",", -1);
                if (values.length != columns.length) {
                    throw new IllegalArgumentException("orders.csv 行列数不一致: " + line);
                }
                Map<String, Object> row = new LinkedHashMap<String, Object>();
                for (int i = 0; i < columns.length; i++) {
                    if ("amount".equals(columns[i])) {
                        row.put(columns[i], new BigDecimal(values[i].trim()));
                    } else {
                        row.put(columns[i], values[i].trim());
                    }
                }
                result.add(row);
            }
        }
        return result;
    }

    private static List<Map<String, Object>> filter(List<Map<String, Object>> rows, Condition c) {
        List<Map<String, Object>> matches = new ArrayList<Map<String, Object>>();
        for (Map<String, Object> row : rows) {
            if (c.test(row)) {
                matches.add(row);
            }
        }
        return matches;
    }

    private static List<String> orderNos(List<Map<String, Object>> rows) {
        List<String> result = new ArrayList<String>();
        for (Map<String, Object> row : rows) {
            result.add(String.valueOf(row.get("orderNo")));
        }
        return result;
    }

    private static void printResult(String label, Condition condition,
                                    List<Map<String, Object>> matches) {
        String first = matches.isEmpty() ? "无" : String.valueOf(matches.get(0).get("orderNo"));
        System.out.println(label + ": " + condition + " -> 命中=" + matches.size()
                + ", 第一条=" + first);
    }

    private static void testInvalidExpressions(ConditionParser parser) {
        expectInvalid(parser, "amount > 1000 and", "缺少条件");
        expectInvalid(parser, "status in ()", "IN 列表不能为空");
        expectInvalid(parser, "amount > 1000 extra", "多余 token");
        expectInvalid(parser, "(status = PAID", "缺少右括号");
        expectInvalid(parser, "status in (PAID SHIPPED)", "应为逗号");
    }

    private static void expectInvalid(ConditionParser parser, String expr, String expectedPart) {
        try {
            parser.parse(expr);
            throw new AssertionError("非法表达式应抛 IllegalArgumentException: " + expr);
        } catch (IllegalArgumentException expected) {
            check(expected.getMessage().contains("表达式解析失败"),
                    "异常消息应说明解析失败: " + expected.getMessage());
            check(expected.getMessage().contains(expectedPart)
                            || expected.getMessage().contains("token#")
                            || expected.getMessage().contains("位置"),
                    "异常消息应指出位置或 token: " + expected.getMessage());
        }
    }

    private static void check(boolean condition, String message) {
        if (!condition) {
            throw new AssertionError(message);
        }
    }
}
