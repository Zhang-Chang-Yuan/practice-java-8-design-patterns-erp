package erp.factorymethod.p3;

import java.io.BufferedReader;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * 解析器工厂：按注册顺序选择第一个 supports() 为真的解析器。
 * 新增 JSON 等格式时只需实现 InboundParser 并注册，不用改本工厂。
 */
public class InboundParserFactory {
    private final List<InboundParser> parsers = new ArrayList<InboundParser>();

    public InboundParserFactory() {
        register(new CsvInboundParser());
        register(new XmlInboundParser());
    }

    public void register(InboundParser parser) {
        if (parser == null) {
            throw new IllegalArgumentException("parser 不能为空");
        }
        if (parser.name() == null || parser.name().trim().isEmpty()) {
            throw new IllegalArgumentException("parser.name() 不能为空");
        }
        for (InboundParser existing : parsers) {
            if (existing.name().equals(parser.name())) {
                throw new IllegalArgumentException("解析器名称重复: " + parser.name());
            }
        }
        parsers.add(parser);
    }

    /**
     * 只读取首行做内容识别，不依赖文件后缀。
     */
    public InboundDoc parse(Path file) throws IOException {
        if (file == null) {
            throw new IllegalArgumentException("file 不能为空");
        }
        String firstLine;
        try (BufferedReader reader = Files.newBufferedReader(file, StandardCharsets.UTF_8)) {
            firstLine = reader.readLine();
        }
        if (firstLine == null) {
            firstLine = "";
        }
        for (InboundParser parser : parsers) {
            if (parser.supports(firstLine)) {
                return parser.parse(file);
            }
        }
        throw new UnsupportedDocumentException(file, parserNames());
    }

    public List<String> parserNames() {
        List<String> names = new ArrayList<String>(parsers.size());
        for (InboundParser parser : parsers) {
            names.add(parser.name());
        }
        return Collections.unmodifiableList(names);
    }
}
