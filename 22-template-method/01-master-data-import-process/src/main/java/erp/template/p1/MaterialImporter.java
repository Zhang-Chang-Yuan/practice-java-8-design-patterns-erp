package erp.template.p1;

import java.util.*;
import java.io.*;
import java.nio.file.*;

/**
 * 物料导入
 */
public class MaterialImporter extends AbstractImporter {
    protected List<String[]> read(Path file) throws IOException {
        // TODO: UTF-8 读，跳过表头
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    protected int validate(String[] row, int lineNo, List<String> errors) {
        // TODO: 物料编码必填、单位必填、编码重复要报错
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    protected String convert(String[] row) {
        // TODO: 拼成 编码|名称|单位
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    protected void persist(List<String> converted) {
        // TODO: 打印写入条数
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }
}
