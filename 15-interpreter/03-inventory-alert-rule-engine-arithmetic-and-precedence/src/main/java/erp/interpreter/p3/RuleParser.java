package erp.interpreter.p3;

import java.util.*;

/**
 * 规则解析器
 */
public class RuleParser {
    private final List<String> tokens = new ArrayList<String>();
    private int pos;

    public Node parse(String expr) {
        // TODO: tokenize 后 parseOr，结束时必须消费完所有 token
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    private Node parseOr() {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    private Node parseAnd() {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    private Node parseCompare() {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    private Node parseAdd() {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    private Node parseMul() {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    private Node parsePrimary() {
        // TODO: 数字、变量、括号
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    private void tokenize(String expr) {
        // TODO: 识别多字符比较符 <= >= != 与标识符
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }
}
