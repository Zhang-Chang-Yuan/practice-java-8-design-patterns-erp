package erp.abstractfactory.p2;

/**
 * 科目表产品。财政/准则差异通过同一组业务科目键映射到本准则编码与名称。
 */
public interface AccountChart {
    boolean exists(String accountKey);

    /** 返回本准则下的科目编码，如 CAS 1001 / IFRS 1000。 */
    String codeOf(String accountKey);

    /** 返回本准则下的科目名称，如 库存现金 / Cash。 */
    String nameOf(String accountKey);
}
