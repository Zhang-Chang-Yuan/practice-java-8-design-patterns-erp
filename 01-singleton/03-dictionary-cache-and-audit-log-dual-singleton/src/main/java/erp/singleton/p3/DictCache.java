package erp.singleton.p3;

import java.util.*;
import java.io.*;
import java.nio.file.*;

/**
 * 字典缓存单例（静态内部类 holder）
 */
public final class DictCache {
    private final Map<String, Map<String, String>> cache = new HashMap<String, Map<String, String>>();
    private final Path dictFile = Paths.get("data/dict.csv");

    private DictCache() {
        // TODO: 加载 CSV 到 cache（跳过分隔行与空行）
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public static DictCache getInstance() {
        // TODO: 用静态内部类 Holder 实现
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public String get(String type, String code) {
        // TODO: 先查缓存，未命中再查一次（模拟回源），仍无返回 null
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public Map<String, String> getAll(String type) {
        // TODO: 返回只读视图
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public void resetForTest() {
        // TODO: 清空缓存
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }
}
