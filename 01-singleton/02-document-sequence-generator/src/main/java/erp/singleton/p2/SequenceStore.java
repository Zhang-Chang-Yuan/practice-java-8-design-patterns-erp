package erp.singleton.p2;

import java.util.*;
import java.nio.file.*;

/**
 * 负责序号的磁盘读写（把 IO 从生成器里拆出来，方便单测替换）
 */
public class SequenceStore {
    public Map<String, Integer> load() {
        // TODO: 读取 data/sequence.properties，文件不存在返回空 Map
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public void save(Map<String, Integer> snapshot) {
        // TODO: 原子写盘（先写 .tmp 再 move，避免写一半断电）
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public Path file() {
        // TODO: 返回序号文件路径
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }
}
