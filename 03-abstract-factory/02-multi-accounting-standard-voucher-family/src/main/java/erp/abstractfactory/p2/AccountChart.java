package erp.abstractfactory.p2;

/**
 * 科目表产品
 */
public interface AccountChart {
    /** TODO: 科目是否存在 */
    boolean exists(String code);

    /** TODO: 科目名称 */
    String nameOf(String code);
}
