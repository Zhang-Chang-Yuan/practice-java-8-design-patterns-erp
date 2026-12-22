package erp.abstractfactory.p3;

import java.util.*;

/**
 * 整套单据（保证同族）
 */
public class DocumentBundle {
    private final Invoice invoice;
    private final PackingList packingList;
    private final CustomsForm customsForm;

    public DocumentBundle(DocumentFactory factory) {
        // TODO: 从同一个工厂创建三份单据
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public void validateSameCountry() {
        // TODO: 三份单据 country() 必须一致，否则抛 IllegalStateException 并打印三者的国家
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public String render(OrderInfo o) {
        // TODO: 先校验再渲染，拼接三份单据文本
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public void replaceInvoice(Invoice invoice) {
        // TODO: 仅供测试使用，替换发票（用来复现串族事故）
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }
}
