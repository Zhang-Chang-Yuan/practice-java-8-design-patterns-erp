package erp.interpreter.p2;

import java.util.ArrayList;
import java.util.List;

/**
 * 手写递归下降解析器。
 * 文法：parseOr -> parseAnd -> parsePrimary；AND 优先级高于 OR，括号改变优先级。
 */
public class ConditionParser {
    private final List<String> tokens = new ArrayList<String>();
    private int pos;
    private String currentExpr = "";

    public Condition parse(String expr) {
        if (expr == null || expr.trim().isEmpty()) {
            throw new IllegalArgumentException("表达式不能为空");
        }
        currentExpr = expr;
        tokenize(expr);
        pos = 0;
        if (tokens.isEmpty()) {
            throw error("表达式为空");
        }
        Condition condition = parseOr();
        if (pos < tokens.size()) {
            throw error("表达式末尾存在多余 token [" + tokens.get(pos) + "]");
        }
        return condition;
    }

    private Condition parseOr() {
        Condition left = parseAnd();
        while (peekKeyword("OR")) {
            pos++;
            Condition right = parseAnd();
            left = new OrCondition(left, right);
        }
        return left;
    }

    private Condition parseAnd() {
        Condition left = parsePrimary();
        while (peekKeyword("AND")) {
            pos++;
            Condition right = parsePrimary();
            left = new AndCondition(left, right);
        }
        return left;
    }

    private Condition parsePrimary() {
        if (pos >= tokens.size()) {
            throw error("缺少条件");
        }
        if ("(".equals(tokens.get(pos))) {
            pos++;
            Condition inner = parseOr();
            if (pos >= tokens.size() || !")".equals(tokens.get(pos))) {
                throw error("缺少右括号 )");
            }
            pos++;
            return inner;
        }
        if (pos + 1 >= tokens.size()) {
            throw error("条件不完整，字段后缺少运算符和值");
        }
        String field = tokens.get(pos++);
        if (isReservedOrDelimiter(field)) {
            throw error("应为字段名，实际 token [" + field + "]");
        }
        String operatorOrIn = tokens.get(pos++);
        if ("IN".equalsIgnoreCase(operatorOrIn)) {
            return parseInTail(field);
        }
        if (isLogicalKeyword(operatorOrIn)) {
            throw error("字段 [" + field + "] 后缺少比较运算符，实际 token [" + operatorOrIn + "]");
        }
        if (isDelimiterToken(operatorOrIn)) {
            throw error("字段 [" + field + "] 后的运算符非法: [" + operatorOrIn + "]");
        }
        if (pos >= tokens.size()) {
            throw error("运算符 [" + operatorOrIn + "] 后缺少比较值");
        }
        String value = tokens.get(pos++);
        if (isDelimiterToken(value) || isLogicalKeyword(value)) {
            throw error("比较值非法: [" + value + "]");
        }
        try {
            return new CompareCondition(field, operatorOrIn, value);
        } catch (IllegalArgumentException e) {
            throw error(e.getMessage());
        }
    }

    private Condition parseInTail(String field) {
        if (pos >= tokens.size() || !"(".equals(tokens.get(pos))) {
            throw error("IN 后应紧跟左括号 (");
        }
        pos++;
        InCondition condition = new InCondition(field);
        if (pos < tokens.size() && ")".equals(tokens.get(pos))) {
            throw error("IN 列表不能为空");
        }
        while (true) {
            if (pos >= tokens.size()) {
                throw error("IN 列表缺少右括号 )");
            }
            String value = tokens.get(pos++);
            if (")".equals(value) || ",".equals(value) || "(".equals(value)) {
                throw error("IN 列表值非法: [" + value + "]");
            }
            if (isLogicalKeyword(value)) {
                throw error("IN 列表值不能是逻辑关键字: [" + value + "]");
            }
            condition.add(value);
            if (pos >= tokens.size()) {
                throw error("IN 列表缺少右括号 )");
            }
            String separator = tokens.get(pos++);
            if (")".equals(separator)) {
                break;
            }
            if (!",".equals(separator)) {
                throw error("IN 列表值之间应为逗号，实际 token [" + separator + "]");
            }
        }
        return condition;
    }

    private void tokenize(String expr) {
        tokens.clear();
        int i = 0;
        int len = expr.length();
        while (i < len) {
            char c = expr.charAt(i);
            if (Character.isWhitespace(c)) {
                i++;
                continue;
            }
            if (c == '(' || c == ')' || c == ',') {
                tokens.add(String.valueOf(c));
                i++;
                continue;
            }
            if (i + 1 < len) {
                String two = expr.substring(i, i + 2);
                if (">=".equals(two) || "<=".equals(two)
                        || "!=".equals(two) || "==".equals(two)) {
                    tokens.add(two);
                    i += 2;
                    continue;
                }
            }
            if (c == '>' || c == '<' || c == '=') {
                tokens.add(String.valueOf(c));
                i++;
                continue;
            }
            if (c == '!') {
                throw tokenizeError(expr, i, "单独的 ! 非法，应为 !=");
            }
            if (c == '\'' || c == '"') {
                char quote = c;
                i++;
                StringBuilder sb = new StringBuilder();
                boolean closed = false;
                while (i < len) {
                    char ch = expr.charAt(i++);
                    if (ch == quote) {
                        closed = true;
                        break;
                    }
                    sb.append(ch);
                }
                if (!closed) {
                    throw tokenizeError(expr, i, "字符串未闭合");
                }
                tokens.add(sb.toString());
                continue;
            }
            int start = i;
            while (i < len && !isTokenSeparator(expr.charAt(i))) {
                i++;
            }
            if (start == i) {
                throw tokenizeError(expr, i, "无法识别的字符 '" + expr.charAt(i) + "'");
            }
            tokens.add(expr.substring(start, i));
        }
    }

    private static boolean isTokenSeparator(char c) {
        return Character.isWhitespace(c) || c == '(' || c == ')'
                || c == ',' || c == '<' || c == '>' || c == '=' || c == '!';
    }

    private boolean peekKeyword(String keyword) {
        return pos < tokens.size() && keyword.equalsIgnoreCase(tokens.get(pos));
    }

    private boolean isLogicalKeyword(String token) {
        return "AND".equalsIgnoreCase(token) || "OR".equalsIgnoreCase(token);
    }

    private boolean isDelimiterToken(String token) {
        return "(".equals(token) || ")".equals(token) || ",".equals(token);
    }

    private boolean isReservedOrDelimiter(String token) {
        return isDelimiterToken(token) || isLogicalKeyword(token)
                || "IN".equalsIgnoreCase(token);
    }

    private IllegalArgumentException error(String message) {
        return new IllegalArgumentException("表达式解析失败 [" + currentExpr
                + "] 在 token#" + pos + ": " + message);
    }

    private static IllegalArgumentException tokenizeError(String expr, int charIndex, String message) {
        return new IllegalArgumentException("表达式解析失败 [" + expr
                + "] 在位置 " + charIndex + ": " + message);
    }
}
