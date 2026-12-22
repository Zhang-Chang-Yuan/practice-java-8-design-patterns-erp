package erp.template.p1;

import java.util.*;
import java.io.*;
import java.nio.file.*;

/**
 * 导入模板
 */
public abstract class AbstractImporter {
    public final ImportResult importFile(Path file) {
        // TODO: 计时 + 五步编排 + 异常捕获；步骤名写进 failedStep
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    /** TODO: 读取原始行 */
    protected abstract List<String[]> read(Path file) throws IOException;

    /** TODO: 校验一行，返回错误数 */
    protected abstract int validate(String[] row, int lineNo, List<String> errors);

    /** TODO: 转换成入库格式（一行文本） */
    protected abstract String convert(String[] row);

    /** TODO: 写入（内存即可） */
    protected abstract void persist(List<String> converted);

    protected boolean skipInvalidRows() {
        // TODO: 钩子：脏数据是跳过还是整批失败，默认 false
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }
}
