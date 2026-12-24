package erp.bridge.p3;

/** 快递面单（100 x 150 标签）。 */
public class ShippingLabel extends Document {
    public String paperType() {
        return PaperType.LABEL_100x150;
    }

    public String documentName() {
        return "快递面单";
    }

    public String buildContent() {
        return "^XA\n^FO50,50^ADN,36,20^FDSO20261221001^FS\n"
                + "^FO50,100^ADN,24,15^FD收件人: 张三^FS\n^XZ";
    }
}
