package erp.command.p2;

import java.util.*;

/**
 * 内存账套（接收者）
 */
public class Ledger {
    private final Map<String, Voucher> posted = new LinkedHashMap<String, Voucher>();

    public void post(Voucher v) {
        // TODO: 已存在则抛 IllegalStateException（幂等）
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public void unpost(Voucher v) {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public int size() {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public Set<String> voucherNos() {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }
}
