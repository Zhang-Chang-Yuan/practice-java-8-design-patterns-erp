package erp.abstractfactory.p2;

import java.util.Map;

/** 科目表公共实现：业务科目键 -> 本准则编码/名称。 */
abstract class AbstractAccountChart implements AccountChart {
    private final Map<String, String> codes;
    private final Map<String, String> names;

    protected AbstractAccountChart(Map<String, String> codes, Map<String, String> names) {
        this.codes = codes;
        this.names = names;
    }

    public boolean exists(String accountKey) {
        return accountKey != null && codes.containsKey(accountKey);
    }

    public String codeOf(String accountKey) {
        String code = codes.get(accountKey);
        if (code == null) {
            throw new IllegalArgumentException("当前准则不存在科目: " + accountKey);
        }
        return code;
    }

    public String nameOf(String accountKey) {
        String name = names.get(accountKey);
        if (name == null) {
            throw new IllegalArgumentException("当前准则不存在科目: " + accountKey);
        }
        return name;
    }
}
