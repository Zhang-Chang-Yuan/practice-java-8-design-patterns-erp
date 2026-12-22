package erp.abstractfactory.p3;

import java.util.*;

/**
 * 装箱单
 */
public interface PackingList {
    /** TODO: 国家标识 */
    String country();

    /** TODO: 渲染 */
    String render(OrderInfo o);
}
