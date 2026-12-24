package erp.abstractfactory.p2;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * 记账服务：只依赖 AccountingFactory 和抽象产品，不出现具体产品类名。
 */
public class AccountingService {
    private final AccountingFactory factory;

    public AccountingService(AccountingFactory factory) {
        if (factory == null) {
            throw new IllegalArgumentException("AccountingFactory 不能为空");
        }
        this.factory = factory;
    }

    /**
     * 交易 Map 约定字段：voucherNo、account（业务科目键 CASH/AP/REVENUE）、debit、credit。
     */
    public String closeMonth(List<Map<String, Object>> transactions) {
        if (transactions == null) {
            throw new IllegalArgumentException("transactions 不能为空");
        }
        AccountChart chart = factory.createChart();
        Map<String, Voucher> vouchers = new LinkedHashMap<String, Voucher>();

        int row = 0;
        for (Map<String, Object> transaction : transactions) {
            row++;
            if (transaction == null) {
                throw new IllegalArgumentException("第 " + row + " 条交易为空");
            }
            String voucherNo = text(transaction, "voucherNo", row);
            String account = text(transaction, "account", row);
            BigDecimal debit = amount(transaction, "debit", row);
            BigDecimal credit = amount(transaction, "credit", row);
            if (!chart.exists(account)) {
                throw new IllegalArgumentException("第 " + row + " 条交易科目不存在: " + account
                        + "，准则=" + factory.standard());
            }
            Voucher voucher = vouchers.get(voucherNo);
            if (voucher == null) {
                voucher = factory.createVoucher(voucherNo);
                vouchers.put(voucherNo, voucher);
            }
            voucher.addEntry(account, debit, credit);
        }

        for (Voucher voucher : vouchers.values()) {
            if (!voucher.isBalanced()) {
                throw new IllegalStateException("凭证 [" + voucher.voucherNo()
                        + "] 借贷不平衡，差额=" + voucher.difference().toPlainString());
            }
        }

        BalanceReport report = factory.createReport();
        return report.render(new ArrayList<Voucher>(vouchers.values()));
    }

    public String standard() {
        return factory.standard();
    }

    private static String text(Map<String, Object> transaction, String field, int row) {
        Object value = transaction.get(field);
        if (value == null || value.toString().trim().isEmpty()) {
            throw new IllegalArgumentException("第 " + row + " 条交易缺少字段 " + field);
        }
        return value.toString().trim();
    }

    private static BigDecimal amount(Map<String, Object> transaction, String field, int row) {
        Object value = transaction.get(field);
        if (value == null) {
            return BigDecimal.ZERO;
        }
        if (value instanceof BigDecimal) {
            return (BigDecimal) value;
        }
        if (value instanceof Number) {
            return new BigDecimal(value.toString());
        }
        if (value instanceof String) {
            try {
                return new BigDecimal(((String) value).trim());
            } catch (NumberFormatException e) {
                throw new IllegalArgumentException("第 " + row + " 条交易字段 " + field
                        + " 不是合法金额: " + value, e);
            }
        }
        throw new IllegalArgumentException("第 " + row + " 条交易字段 " + field
                + " 类型不支持: " + value.getClass().getName());
    }
}
