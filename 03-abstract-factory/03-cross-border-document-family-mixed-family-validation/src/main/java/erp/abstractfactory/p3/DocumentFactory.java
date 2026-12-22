package erp.abstractfactory.p3;

import java.util.*;

/**
 * 单据族工厂
 */
public interface DocumentFactory {
    /** TODO: 创建发票 */
    Invoice createInvoice();

    /** TODO: 创建装箱单 */
    PackingList createPackingList();

    /** TODO: 创建报关单 */
    CustomsForm createCustomsForm();

    /** TODO: 族标识 */
    String country();
}
