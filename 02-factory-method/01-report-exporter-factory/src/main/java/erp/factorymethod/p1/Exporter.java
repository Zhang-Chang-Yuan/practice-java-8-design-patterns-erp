package erp.factorymethod.p1;

import java.io.IOException;
import java.nio.file.Path;
import java.util.List;

/**
 * 报表导出器产品接口。
 */
public interface Exporter {
    /** 返回小写格式名，例如 csv / pdf。 */
    String format();

    /**
     * 把二维表写到目标文件。
     *
     * @param rows   每一行是一组字段，第一行是否为表头由调用方决定
     * @param target 输出文件，父目录不存在时由导出器工厂负责创建
     * @throws IOException 文件写入失败
     */
    void export(List<String[]> rows, Path target) throws IOException;
}
