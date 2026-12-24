package erp.factorymethod.p3;

import java.io.IOException;
import java.math.BigDecimal;
import java.nio.file.Path;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;

import javax.xml.parsers.ParserConfigurationException;
import javax.xml.parsers.SAXParser;
import javax.xml.parsers.SAXParserFactory;

import org.xml.sax.Attributes;
import org.xml.sax.Locator;
import org.xml.sax.SAXException;
import org.xml.sax.SAXParseException;
import org.xml.sax.helpers.DefaultHandler;

/**
 * XML 入库单解析器。使用 JDK 自带 SAX，解析过程中保留 Locator 行号用于错误定位。
 */
public class XmlInboundParser implements InboundParser {
    private static final String NAME = "xml";

    public String name() {
        return NAME;
    }

    public boolean supports(String firstLine) {
        if (firstLine == null) {
            return false;
        }
        String normalized = firstLine.trim();
        if (normalized.startsWith("\uFEFF")) {
            normalized = normalized.substring(1).trim();
        }
        return normalized.toLowerCase(java.util.Locale.ROOT).startsWith("<?xml");
    }

    public InboundDoc parse(Path file) throws IOException {
        if (file == null) {
            throw new IllegalArgumentException("file 不能为空");
        }
        SAXParserFactory factory = SAXParserFactory.newInstance();
        factory.setNamespaceAware(false);
        try {
            factory.setFeature("http://apache.org/xml/features/disallow-doctype-decl", true);
            factory.setFeature("http://xml.org/sax/features/external-general-entities", false);
            factory.setFeature("http://xml.org/sax/features/external-parameter-entities", false);
        } catch (ParserConfigurationException e) {
            throw new IOException("配置 XML 解析器失败", e);
        } catch (SAXException e) {
            throw new IOException("配置 XML 解析器安全特性失败", e);
        }

        final InboundDoc[] docHolder = new InboundDoc[1];
        DefaultHandler handler = new DefaultHandler() {
            private Locator locator;

            @Override
            public void setDocumentLocator(Locator locator) {
                this.locator = locator;
            }

            @Override
            public void startElement(String uri, String localName, String qName, Attributes attributes)
                    throws SAXException {
                int lineNo = locator == null ? 0 : locator.getLineNumber();
                if ("inbound".equals(qName)) {
                    if (docHolder[0] != null) {
                        throw new IllegalArgumentException("第 " + lineNo + " 行: 存在重复的 inbound 根节点");
                    }
                    String docNo = requireAttribute(attributes, "docNo", lineNo);
                    String supplier = requireAttribute(attributes, "supplier", lineNo);
                    String dateText = requireAttribute(attributes, "date", lineNo);
                    LocalDate date;
                    try {
                        date = LocalDate.parse(dateText.trim());
                    } catch (DateTimeParseException e) {
                        throw new IllegalArgumentException("第 " + lineNo + " 行: date 不是合法日期: "
                                + dateText, e);
                    }
                    docHolder[0] = new InboundDoc(docNo.trim(), supplier.trim(), date);
                } else if ("line".equals(qName)) {
                    if (docHolder[0] == null) {
                        throw new IllegalArgumentException("第 " + lineNo + " 行: line 节点必须位于 inbound 内");
                    }
                    String item = requireAttribute(attributes, "item", lineNo);
                    String qtyText = requireAttribute(attributes, "qty", lineNo);
                    BigDecimal qty;
                    try {
                        qty = new BigDecimal(qtyText.trim());
                    } catch (NumberFormatException e) {
                        throw new IllegalArgumentException("第 " + lineNo + " 行: qty 不是合法数字: "
                                + qtyText, e);
                    }
                    docHolder[0].addLine(new InboundLine(item.trim(), qty,
                            attributes.getValue("batch"), lineNo));
                }
            }
        };

        SAXParser parser;
        try {
            parser = factory.newSAXParser();
        } catch (ParserConfigurationException e) {
            throw new IOException("创建 XML 解析器失败", e);
        } catch (SAXException e) {
            throw new IOException("创建 XML 解析器失败", e);
        }

        try {
            parser.parse(file.toFile(), handler);
        } catch (SAXParseException e) {
            throw new IllegalArgumentException("第 " + e.getLineNumber() + " 行: XML 格式错误: "
                    + e.getMessage(), e);
        } catch (SAXException e) {
            throw new IllegalArgumentException("XML 解析失败: " + e.getMessage(), e);
        }

        if (docHolder[0] == null) {
            throw new IllegalArgumentException("XML 缺少 inbound 根节点");
        }
        return docHolder[0];
    }

    private static String requireAttribute(Attributes attributes, String name, int lineNo) {
        String value = attributes.getValue(name);
        if (value == null || value.trim().isEmpty()) {
            throw new IllegalArgumentException("第 " + lineNo + " 行: 缺少必需属性 [" + name + "]");
        }
        return value;
    }
}
