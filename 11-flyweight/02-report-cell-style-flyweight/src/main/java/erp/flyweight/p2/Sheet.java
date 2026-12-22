package erp.flyweight.p2;

import java.util.*;

/**
 * 工作表
 */
public class Sheet {
    private final List<Cell> cells = new ArrayList<Cell>();

    public void fill(int rows, int cols, StyleFactory factory) {
        // TODO: 按行列奇偶用 3 种样式填充，value 为 r*c
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public int cellCount() {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public long distinctStyles() {
        // TODO: 按 style 去重计数
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }
}
