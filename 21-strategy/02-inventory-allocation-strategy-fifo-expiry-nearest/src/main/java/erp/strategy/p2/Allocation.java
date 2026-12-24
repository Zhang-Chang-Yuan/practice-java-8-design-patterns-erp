package erp.strategy.p2;

/** 单个批次的分配结果。 */
public class Allocation {
    private final String batchNo;
    private final int qty;

    public Allocation(String batchNo, int qty) {
        if (batchNo == null || batchNo.trim().isEmpty()) {
            throw new IllegalArgumentException("batchNo 不能为空");
        }
        if (qty <= 0) {
            throw new IllegalArgumentException("分配数量必须大于 0");
        }
        this.batchNo = batchNo.trim();
        this.qty = qty;
    }

    public String getBatchNo() { return batchNo; }
    public int getQty() { return qty; }

    @Override
    public String toString() {
        return batchNo + ":" + qty;
    }
}
