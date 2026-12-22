package erp.factorymethod.p3;

import java.util.*;
import java.io.*;
import java.nio.file.*;

/**
 * 解析器工厂（按 supports 自识别）
 */
public class InboundParserFactory {
    private final List<InboundParser> parsers = new ArrayList<InboundParser>();

    public InboundParserFactory() {
        // TODO: 注册 CsvInboundParser（XML 由你自己加）
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public void register(InboundParser parser) {
        // TODO: 追加到列表
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public InboundDoc parse(Path file) throws IOException {
        // TODO: 读首行 -> 找 parser -> 解析；无匹配抛 UnsupportedDocumentException
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public List<String> parserNames() {
        // TODO: 返回所有解析器名
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }
}
