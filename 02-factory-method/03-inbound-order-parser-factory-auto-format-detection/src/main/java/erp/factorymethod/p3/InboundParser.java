package erp.factorymethod.p3;

import java.io.IOException;
import java.nio.file.Path;

/**
 * 入库单解析器统一接口。
 */
public interface InboundParser {
    /** 解析器名称，用于日志与异常提示。 */
    String name();

    /** 根据文件首行判断是否支持该文档。 */
    boolean supports(String firstLine);

    /** 解析文件为统一入库单。 */
    InboundDoc parse(Path file) throws IOException;
}
