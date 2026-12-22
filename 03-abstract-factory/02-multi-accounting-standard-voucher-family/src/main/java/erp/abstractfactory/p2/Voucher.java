package erp.abstractfactory.p2;

import java.math.BigDecimal;

/**
 * 凭证产品
 */
public interface Voucher {
    /** TODO: 加一条分录 */
    void addEntry(String account, BigDecimal debit, BigDecimal credit);

    /** TODO: 借贷是否相等 */
    boolean isBalanced();

    /** TODO: 文本形式 */
    String render();
}
