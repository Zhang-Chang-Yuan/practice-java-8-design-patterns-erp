package erp.flyweight.p3;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;

/** 脱敏器：用户上下文与原始行通过参数传入，不污染享元。 */
public class DataMasker {
    public String mask(String value, FieldPermission p) {
        if (p == null) {
            throw new IllegalArgumentException("FieldPermission 不能为空");
        }
        if (value == null) {
            return null;
        }
        if (FieldPermission.HIDE.equals(p.getMaskType())) {
            return "***";
        }
        if (FieldPermission.VISIBLE.equals(p.getMaskType())) {
            return value;
        }
        if (FieldPermission.MASK.equals(p.getMaskType())) {
            return maskByRule(value, p.getMaskRule());
        }
        throw new IllegalArgumentException("未知 maskType: " + p.getMaskType());
    }

    /** 返回新 Map，不修改入参 row。 */
    public Map<String, String> maskRow(Map<String, String> row,
                                       UserContext user,
                                       PermissionFactory factory) {
        if (row == null) {
            throw new IllegalArgumentException("row 不能为空");
        }
        if (user == null) {
            throw new IllegalArgumentException("user 不能为空");
        }
        if (factory == null) {
            throw new IllegalArgumentException("factory 不能为空");
        }
        Map<String, String> result = new LinkedHashMap<String, String>();
        for (Map.Entry<String, String> entry : row.entrySet()) {
            FieldPermission permission = factory.get(user.getRole(), entry.getKey());
            result.put(entry.getKey(), mask(entry.getValue(), permission));
        }
        return result;
    }

    private String maskByRule(String value, String rule) {
        String normalized = rule == null ? "" : rule.trim().toLowerCase(Locale.ROOT);
        if ("phone".equals(normalized)) {
            int len = value.length();
            if (len >= 7) {
                return value.substring(0, 3) + "****" + value.substring(len - 4);
            }
            return stars(len);
        }
        if ("money".equals(normalized)) {
            try {
                return new BigDecimal(value.replace(",", "").trim())
                        .setScale(2, RoundingMode.HALF_UP).toPlainString();
            } catch (NumberFormatException e) {
                throw new IllegalArgumentException("money 规则的值不是合法金额: " + value, e);
            }
        }
        if ("name".equals(normalized)) {
            if (value.length() <= 1) {
                return value.isEmpty() ? "" : "*";
            }
            return value.charAt(0) + stars(value.length() - 1);
        }
        if ("idcard".equals(normalized)) {
            int len = value.length();
            if (len >= 10) {
                return value.substring(0, 6) + stars(len - 10) + value.substring(len - 4);
            }
            return stars(len);
        }
        throw new IllegalArgumentException("未知脱敏规则: " + rule);
    }

    private static String stars(int count) {
        StringBuilder sb = new StringBuilder(count);
        for (int i = 0; i < count; i++) {
            sb.append('*');
        }
        return sb.toString();
    }
}
