package erp.observer.p3;

import java.util.*;

/**
 * 风控监听器（故意抛异常）
 */
public class RiskListener implements EventListener {
    public void onEvent(Object event) {
        // TODO: 金额 > 10000 时抛 IllegalStateException（模拟风控拦截）
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public String name() {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }
}
