package erp.abstractfactory.p3;

import java.util.*;

/**
 * 中国单据族
 */
public class CnDocumentFactory implements DocumentFactory {
    public Invoice createInvoice() {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public PackingList createPackingList() {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public CustomsForm createCustomsForm() {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public String country() {
        // TODO: 返回 CN
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }
}
