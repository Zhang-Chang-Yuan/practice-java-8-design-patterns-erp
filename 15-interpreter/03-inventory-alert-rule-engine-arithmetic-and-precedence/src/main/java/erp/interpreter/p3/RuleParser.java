package erp.interpreter.p3;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/**
 * 规则表达式递归下降解析器。
 * 优先级从低到高：or → and → not → 比较 → 加减 → 乘除 → 括号/原子。
 */
public class RuleParser {
    private final List<String> tokens = new ArrayList<String>();
    private int pos;
    private String currentExpr = "";

    public Node parse(String expr) {
        if (expr == null || expr.trim().isEmpty()) {
            throw new IllegalArgumentException("表达式不能为空");
        }
        currentExpr = expr;
        tokenize(expr);
        pos = 0;
        if (tokens.isEmpty()) {
            throw error("表达式为空");
        }
        Node node = parseOr();
        if (pos < tokens.size()) {
            throw error("表达式末尾存在多余 token [" + tokens.get(pos) + "]");
        }
        return node;
    }

    private Node parseOr() {
        Node left = parseAnd();
        while (peekKeyword("or")) {
            pos++;
            Node right = parseAnd();
            left = new LogicalNode("or", left, right);
        }
        return left;
    }

    private Node parseAnd() {
        Node left = parseNot();
        while (peekKeyword("and")) {
            pos++;
            Node right = parseNot();
            left = new LogicalNode("and", left, right);
        }
        return left;
    }

    private Node parseNot() {
        if (peekKeyword("not")) {
            pos++;
            return new LogicalNode("not", parseNot(), null);
        }
        return parseCompare();
    }

    private Node parseCompare() {
        Node left = parseAdd();
        if (pos < tokens.size() && isCompareOp(tokens.get(pos))) {
            String op = tokens.get(pos++);
            Node right = parseAdd();
            return new CompareNode(op, left, right);
        }
        return left;
    }

    private Node parseAdd() {
        Node left = parseMul();
        while (pos < tokens.size()
                && ("+".equals(tokens.get(pos)) || "-".equals(tokens.get(pos)))) {
            char op = tokens.get(pos++).charAt(0);
            Node right = parseMul();
            left = new ArithNode(op, left, right);
        }
        return left;
    }

    private Node parseMul() {
        Node left = parsePrimary();
        while (pos < tokens.size()
                && ("*".equals(tokens.get(pos)) || "/".equals(tokens.get(pos)))) {
            char op = tokens.get(pos++).charAt(0);
            Node right = parsePrimary();
            left = new ArithNode(op, left, right);
        }
        return left;
    }

    private Node parsePrimary() {
        if (pos >= tokens.size()) {
            throw error("缺少操作数");
        }
        String token = tokens.get(pos);
        if ("(".equals(token)) {
            pos++;
            Node inner = parseOr();
            if (pos >= tokens.size() || !")".equals(tokens.get(pos))) {
                throw error("缺少右括号 )");
            }
            pos++;
            return inner;
        }
        if ("+".equals(token) || "-".equals(token)) {
            pos++;
            Node operand = parsePrimary();
            if ("+".equals(token)) {
                return operand;
            }
            return new ArithNode('-', new NumberNode(BigDecimal.ZERO), operand);
        }
        if (isNumberToken(token)) {
            pos++;
            try {
                return new NumberNode(new BigDecimal(token));
            } catch (NumberFormatException e) {
                throw error("非法数字 token [" + token + "]");
            }
        }
        if (isIdentifier(token)) {
            pos++;
            return new VariableNode(token);
        }
        throw error("非法 token [" + token + "]");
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
            if (c == '(' || c == ')') {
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
            if (c == '>' || c == '<' || c == '=' || c == '+'
                    || c == '-' || c == '*' || c == '/') {
                tokens.add(String.valueOf(c));
                i++;
                continue;
            }
            if (c == '!') {
                throw tokenizeError(expr, i, "单独的 ! 非法，应为 !=");
            }
            if (Character.isDigit(c) || (c == '.' && i + 1 < len
                    && Character.isDigit(expr.charAt(i + 1)))) {
                int start = i;
                boolean seenDot = false;
                while (i < len) {
                    char d = expr.charAt(i);
                    if (Character.isDigit(d)) {
                        i++;
                    } else if (d == '.' && !seenDot) {
                        seenDot = true;
                        i++;
                    } else {
                        break;
                    }
                }
                tokens.add(expr.substring(start, i));
                continue;
            }
            if (Character.isLetter(c) || c == '_') {
                int start = i;
                while (i < len) {
                    char d = expr.charAt(i);
                    if (Character.isLetterOrDigit(d) || d == '_') {
                        i++;
                    } else {
                        break;
                    }
                }
                tokens.add(expr.substring(start, i));
                continue;
            }
            throw tokenizeError(expr, i, "无法识别字符 '" + c + "'");
        }
    }

    private boolean peekKeyword(String keyword) {
        return pos < tokens.size() && keyword.equalsIgnoreCase(tokens.get(pos));
    }

    private static boolean isCompareOp(String token) {
        return ">".equals(token) || ">=".equals(token) || "<".equals(token)
                || "<=".equals(token) || "=".equals(token) || "==".equals(token)
                || "!=".equals(token);
    }

    private static boolean isNumberToken(String token) {
        if (token == null || token.isEmpty()) {
            return false;
        }
        boolean digit = false;
        boolean dot = false;
        for (int i = 0; i < token.length(); i++) {
            char c = token.charAt(i);
            if (Character.isDigit(c)) {
                digit = true;
            } else if (c == '.' && !dot) {
                dot = true;
            } else {
                return false;
            }
        }
        return digit;
    }

    private static boolean isIdentifier(String token) {
        if (token == null || token.isEmpty()) {
            return false;
        }
        char first = token.charAt(0);
        if (!Character.isLetter(first) && first != '_') {
            return false;
        }
        for (int i = 1; i < token.length(); i++) {
            char c = token.charAt(i);
            if (!Character.isLetterOrDigit(c) && c != '_') {
                return false;
            }
        }
        return true;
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
