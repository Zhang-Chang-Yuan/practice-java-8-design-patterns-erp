package erp.command.p2;

/** 过账命令。 */
public class PostVoucherCommand implements Command {
    private final Ledger ledger;
    private final Voucher voucher;

    public PostVoucherCommand(Ledger ledger, Voucher voucher) {
        if (ledger == null || voucher == null) {
            throw new IllegalArgumentException("ledger/voucher 不能为空");
        }
        this.ledger = ledger;
        this.voucher = voucher;
    }

    public void execute() {
        ledger.post(voucher);
    }

    public void undo() {
        ledger.unpost(voucher);
    }

    public String description() {
        return "过账[" + voucher.getVoucherNo() + "] " + voucher.getSummary()
                + " 金额=" + voucher.getAmount().toPlainString();
    }
}
