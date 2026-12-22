package erp.bridge.p3;

/**
 * 打印机实现化接口
 */
public interface Printer {
    /** TODO: 是否支持该纸张 */
    boolean support(String paperType);

    /** TODO: 输出内容 */
    void print(String content);

    /** TODO: 打印机名 */
    String name();
}
