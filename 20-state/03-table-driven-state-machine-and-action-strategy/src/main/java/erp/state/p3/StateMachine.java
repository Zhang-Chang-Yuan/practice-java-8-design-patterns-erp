package erp.state.p3;

import java.util.*;
import java.nio.file.*;

/**
 * 表驱动状态机
 */
public class StateMachine {
    private final List<Transition> transitions = new ArrayList<Transition>();
    private final Map<String, Action> actions = new HashMap<String, Action>();
    private final Map<String, Guard> guards = new HashMap<String, Guard>();

    public void load(Path csv) {
        // TODO: 解析 CSV（跳过注释与空行），构建 Transition 列表
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public void registerAction(String name, Action action) {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public void registerGuard(String name, Guard guard) {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public String fire(String current, String event, TransitionContext ctx) {
        // TODO: 找转换 -> guard 校验 -> 执行 action -> 返回新状态；找不到抛异常并列出可用事件
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public Set<String> eventsOf(String current) {
        // TODO: 补全实现，参考 README 第 2 节需求
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }
}
