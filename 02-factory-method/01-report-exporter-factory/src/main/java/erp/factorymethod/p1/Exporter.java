package erp.factorymethod.p1;

import java.util.*;
import java.io.*;
import java.nio.file.*;

/**
 * 导出器产品接口
 */
public interface Exporter {
    /** TODO: 返回格式名，如 csv / pdf */
    String format();

    /** TODO: 把二维表写到目标文件 */
    void export(List<String[]> rows, Path target) throws IOException;
}
