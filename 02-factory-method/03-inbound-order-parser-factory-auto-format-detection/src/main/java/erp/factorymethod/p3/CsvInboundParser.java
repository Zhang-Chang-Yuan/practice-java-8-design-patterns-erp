package erp.factorymethod.p3;

import java.io.*;
import java.nio.file.*;

/**
 * CSV 解析器
 */
public class CsvInboundParser implements InboundParser {
    public String name() {
        // TODO: 返回 csv
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public boolean supports(String firstLine) {
        // TODO: 首行包含 docNo,supplier,item,qty,batch 才返回 true
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public InboundDoc parse(Path file) throws IOException {
        // TODO: 按 UTF-8 读，跳过表头，逐行拆分；列数不对要报行号
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }
}
