package erp.bridge.p3;

/** 拣货单（A4 三联）。 */
public class PickingList extends Document {
    public String paperType() {
        return PaperType.A4_MULTI;
    }

    public String documentName() {
        return "拣货单";
    }

    public String buildContent() {
        return "SO20261221001 | M001 x10 | 库位 A-01\n"
                + "SO20261221001 | M002 x5  | 库位 B-02\n"
                + "SO20261221002 | M003 x2  | 库位 C-03";
    }
}
