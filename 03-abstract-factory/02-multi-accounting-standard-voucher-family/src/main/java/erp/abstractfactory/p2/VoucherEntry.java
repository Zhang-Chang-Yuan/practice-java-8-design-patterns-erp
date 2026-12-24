package erp.abstractfactory.p2;

import java.math.BigDecimal;

/** 凭证分录（不可变值对象）。 */
public final class VoucherEntry {
    private final String accountKey;
    private final BigDecimal debit;
    private final BigDecimal credit;

    public VoucherEntry(String accountKey, BigDecimal debit, BigDecimal credit) {
        this.accountKey = accountKey;
        this.debit = debit;
        this.credit = credit;
    }

    public String getAccountKey() {
        return accountKey;
    }

    public BigDecimal getDebit() {
        return debit;
    }

    public BigDecimal getCredit() {
        return credit;
    }
}
