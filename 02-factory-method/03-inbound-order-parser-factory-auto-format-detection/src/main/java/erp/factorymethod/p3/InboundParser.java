package erp.factorymethod.p3;

import java.io.*;
import java.nio.file.*;

/**
 * 入库单解析器
 */
public interface InboundParser {
    /** TODO: 解析器名，用于日志 */
    String name();

    /** TODO: 根据首行判断是否支持 */
    boolean supports(String firstLine);

    /** TODO: 解析文件 */
    InboundDoc parse(Path file) throws IOException;
}
