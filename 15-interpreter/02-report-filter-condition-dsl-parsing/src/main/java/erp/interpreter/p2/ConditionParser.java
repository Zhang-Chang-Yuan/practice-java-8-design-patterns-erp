package erp.interpreter.p2;

import java.util.*;

/**
 * 递归下降解析器
 */
public class ConditionParser {
    private final List<String> tokens = new ArrayList<String>();
    private int pos;

    public Condition parse(String expr) {
        // TODO: 先 tokenize（注意 in (A,B) 里的逗号与括号），再 parseOr
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    private void tokenize(String expr) {
        // TODO: 按空格与括号切分，保留 ( ) , 作为独立 token
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    private Condition parseOr() {
        // TODO: parseAnd (OR parseAnd)*
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    private Condition parseAnd() {
        // TODO: parsePrimary (AND parsePrimary)*
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    private Condition parsePrimary() {
        // TODO: 处理括号递归 + 终结条件
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }
}
