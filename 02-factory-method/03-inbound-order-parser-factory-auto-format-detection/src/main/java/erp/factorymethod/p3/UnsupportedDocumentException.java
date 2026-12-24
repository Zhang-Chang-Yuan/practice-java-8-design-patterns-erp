package erp.factorymethod.p3;

import java.nio.file.Path;
import java.util.List;

/**
 * 无法识别入库单格式时抛出的业务异常。
 */
public class UnsupportedDocumentException extends RuntimeException {
    private final Path file;

    public UnsupportedDocumentException(Path file, List<String> supportedParsers) {
        super("无法识别的入库单文件 [" + (file == null ? "null" : file.getFileName())
                + "]，已注册解析器: " + supportedParsers);
        this.file = file;
    }

    public Path getFile() {
        return file;
    }
}
