package erp.abstractfactory.p2;

import java.math.BigDecimal;
import java.util.List;

/** 凭证产品。 */
public interface Voucher {
    void addEntry(String account, BigDecimal debit, BigDecimal credit);

    boolean isBalanced();

    /** 借方合计 - 贷方合计；为 0 表示平衡。 */
    BigDecimal difference();

    String voucherNo();

    List<VoucherEntry> entries();

    String render();
}
