package erp.abstractfactory.p2;

import java.util.*;

/**
 * 资产负债表产品
 */
public interface BalanceReport {
    /** TODO: 按科目汇总借贷并渲染 */
    String render(List<Voucher> vouchers);
}
