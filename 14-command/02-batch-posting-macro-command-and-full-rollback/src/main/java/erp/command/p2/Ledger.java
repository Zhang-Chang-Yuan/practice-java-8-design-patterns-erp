package erp.command.p2;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;

/** 内存账套（接收者）：同一凭证号重复过账必须拒绝，这是 replay 幂等的基础。 */
public class Ledger {
    private final Map<String, Voucher> posted = new LinkedHashMap<String, Voucher>();

    public void post(Voucher v) {
        if (v == null) {
            throw new IllegalArgumentException("Voucher 不能为空");
        }
        if (posted.containsKey(v.getVoucherNo())) {
            throw new IllegalStateException("凭证号重复，拒绝过账: " + v.getVoucherNo());
        }
        posted.put(v.getVoucherNo(), v);
    }

    public void unpost(Voucher v) {
        if (v == null) {
            throw new IllegalArgumentException("Voucher 不能为空");
        }
        // 冲销保持幂等：不存在时视为已冲销
        posted.remove(v.getVoucherNo());
    }

    public int size() {
        return posted.size();
    }

    public Set<String> voucherNos() {
        return Collections.unmodifiableSet(new LinkedHashSet<String>(posted.keySet()));
    }
}
