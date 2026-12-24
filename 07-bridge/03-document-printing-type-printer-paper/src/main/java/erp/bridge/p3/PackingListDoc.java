package erp.bridge.p3;

/** 装箱单（A4）。 */
public class PackingListDoc extends Document {
    public String paperType() {
        return PaperType.A4;
    }

    public String documentName() {
        return "装箱单";
    }

    public String buildContent() {
        return "箱号 1: M001 x10, M002 x5\n"
                + "箱号 2: M003 x2\n"
                + "总件数: 3 箱";
    }
}
