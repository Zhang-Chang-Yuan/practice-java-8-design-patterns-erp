package erp.state.p3;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/** 表驱动状态机：转换表来自 CSV，guard/action 以名字映射到策略实现。 */
public class StateMachine {
    private final List<Transition> transitions = new ArrayList<Transition>();
    private final Map<String, Action> actions = new HashMap<String, Action>();
    private final Map<String, Guard> guards = new HashMap<String, Guard>();

    public void load(Path csv) {
        if (csv == null) {
            throw new IllegalArgumentException("csv 不能为空");
        }
        List<Transition> loaded = new ArrayList<Transition>();
        int lineNo = 0;
        try (BufferedReader reader = Files.newBufferedReader(csv, StandardCharsets.UTF_8)) {
            String line;
            while ((line = reader.readLine()) != null) {
                lineNo++;
                if (lineNo == 1 && line.startsWith("\uFEFF")) {
                    line = line.substring(1);
                }
                String trimmed = line.trim();
                if (trimmed.isEmpty() || trimmed.startsWith("#")) {
                    continue;
                }
                String[] cols = trimmed.split(",", -1);
                if (cols.length != 5) {
                    throw new IllegalArgumentException("CSV 第 " + lineNo
                            + " 行应有 5 列: " + line);
                }
                String from = cols[0].trim();
                String event = cols[1].trim();
                String to = cols[2].trim();
                String guardName = cols[3].trim();
                String actionName = cols[4].trim();
                if ("from".equalsIgnoreCase(from) && "event".equalsIgnoreCase(event)) {
                    continue; // 可选表头
                }
                if (!guardName.isEmpty() && !guards.containsKey(guardName)) {
                    throw new IllegalArgumentException("CSV 第 " + lineNo
                            + " 行引用了未注册 guard: " + guardName);
                }
                // 加载阶段即校验 action 名，避免运行期才发现配置错误
                if (!actionName.isEmpty() && !actions.containsKey(actionName)) {
                    throw new IllegalArgumentException("CSV 第 " + lineNo
                            + " 行引用了未注册 action: " + actionName);
                }
                loaded.add(new Transition(from, event, to, guardName, actionName));
            }
        } catch (IOException e) {
            throw new UncheckedIOException("读取状态机 CSV 失败: " + csv, e);
        }
        transitions.clear();
        transitions.addAll(loaded);
    }

    public void registerAction(String name, Action action) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("action 名不能为空");
        }
        if (action == null) {
            throw new IllegalArgumentException("action 不能为空");
        }
        actions.put(name.trim(), action);
    }

    public void registerGuard(String name, Guard guard) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("guard 名不能为空");
        }
        if (guard == null) {
            throw new IllegalArgumentException("guard 不能为空");
        }
        guards.put(name.trim(), guard);
    }

    public String fire(String current, String event, TransitionContext ctx) {
        if (current == null || current.trim().isEmpty()) {
            throw new IllegalArgumentException("current 状态不能为空");
        }
        if (event == null || event.trim().isEmpty()) {
            throw new IllegalArgumentException("event 不能为空");
        }
        if (ctx == null) {
            throw new IllegalArgumentException("ctx 不能为空");
        }
        String from = current.trim();
        String evt = event.trim();
        Transition match = null;
        for (Transition transition : transitions) {
            if (transition.getFrom().equals(from) && transition.getEvent().equals(evt)) {
                match = transition;
                break;
            }
        }
        if (match == null) {
            throw new IllegalStateException("当前状态 " + from + " 不支持事件 " + evt
                    + "，可用事件: " + eventsOf(from));
        }
        // 先 guard 校验，通过后才执行 action
        if (!match.getGuardName().isEmpty()) {
            Guard guard = guards.get(match.getGuardName());
            if (guard == null) {
                throw new IllegalStateException("guard 未注册: " + match.getGuardName());
            }
            if (!guard.test(ctx)) {
                throw new IllegalStateException("状态转换被 guard 拒绝: guard="
                        + match.getGuardName() + "，转换=" + match);
            }
        }
        if (!match.getActionName().isEmpty()) {
            Action action = actions.get(match.getActionName());
            if (action == null) {
                throw new IllegalStateException("action 未注册: " + match.getActionName());
            }
            action.execute(ctx);
        }
        return match.getTo();
    }

    public Set<String> eventsOf(String current) {
        if (current == null || current.trim().isEmpty()) {
            throw new IllegalArgumentException("current 状态不能为空");
        }
        String from = current.trim();
        Set<String> events = new LinkedHashSet<String>();
        for (Transition transition : transitions) {
            if (transition.getFrom().equals(from)) {
                events.add(transition.getEvent());
            }
        }
        return Collections.unmodifiableSet(events);
    }
}
