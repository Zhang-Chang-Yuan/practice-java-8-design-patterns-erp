package erp.bridge.p3;

/** 打印机实现化接口。 */
public interface Printer {
    boolean support(String paperType);

    void print(String content);

    String name();
}
