package erp.template.p1;

import java.util.*;
import java.io.*;
import java.nio.file.*;

/**
 * 价格导入（脏数据跳过）
 */
public class PriceImporter extends AbstractImporter {
    protected List<String[]> read(Path file) throws IOException {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    protected int validate(String[] row, int lineNo, List<String> errors) {
        // TODO: 价格必须为正数
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    protected String convert(String[] row) {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    protected void persist(List<String> converted) {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    protected boolean skipInvalidRows() {
        // TODO: 返回 true
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }
}
