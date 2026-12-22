package erp.flyweight.p3;

import java.util.*;

/**
 * 脱敏器（外在状态由参数传入）
 */
public class DataMasker {
    public String mask(String value, FieldPermission p) {
        // TODO: 按 maskType/maskRule 脱敏；null 值直接返回 null
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public Map<String, String> maskRow(Map<String, String> row, UserContext user, PermissionFactory factory) {
        // TODO: 逐字段取权限并脱敏，返回新 Map（不改入参）
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    private String maskByRule(String value, String rule) {
        // TODO: 支持 phone/money/name/idCard 四种规则
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }
}
