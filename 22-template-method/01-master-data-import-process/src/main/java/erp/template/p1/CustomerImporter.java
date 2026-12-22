package erp.template.p1;

import java.util.*;
import java.io.*;
import java.nio.file.*;

/**
 * 客户导入
 */
public class CustomerImporter extends AbstractImporter {
    protected List<String[]> read(Path file) throws IOException {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    protected int validate(String[] row, int lineNo, List<String> errors) {
        // TODO: 客户编码与名称必填，信用额度必须 >= 0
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
}
