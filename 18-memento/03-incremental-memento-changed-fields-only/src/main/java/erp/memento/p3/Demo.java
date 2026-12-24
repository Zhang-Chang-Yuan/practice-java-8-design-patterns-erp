package erp.memento.p3;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

/** 增量备忘录（只存变更字段）验收演示。 */
public class Demo {
    public static void main(String[] args) {
        Map<String, String> initial = new LinkedHashMap<String, String>();
        initial.put("A", "A0");
        initial.put("B", "B0");
        initial.put("C", "C0");
        initial.put("D", "D0");

        Document doc = new Document(initial);
        History history = new History();

        // 5 次修改，其中 A 改两次
        doc.set("A", "A1");
        doc.set("B", "B1");
        doc.set("A", "A2");
        doc.set("C", "C1");
        doc.set("D", "D1");
        IncrementalMemento m1 = doc.commit("张三");
        history.record(doc, m1);

        check(m1.size() == 4, "5 次修改合并后快照应有 4 条变更，实际=" + m1.size());
        check(m1.getChanges().get(0).getField().equals("A")
                        && "A0".equals(m1.getChanges().get(0).getOldValue())
                        && "A2".equals(m1.getChanges().get(0).getNewValue()),
                "A 字段应合并为 A0 -> A2: " + m1.getChanges().get(0));
        check(changesOrder(m1).equals(Arrays.asList("A", "B", "C", "D")),
                "变更顺序应稳定: " + changesOrder(m1));
        System.out.println("提交快照1: " + m1);
        System.out.println("快照1后状态: " + doc.view());

        try {
            m1.getChanges().add(new FieldChange("X", "1", "2"));
            throw new AssertionError("getChanges() 应返回只读视图");
        } catch (UnsupportedOperationException expected) {
            // 预期
        }

        // 从初始重放：step 0 回到初始；step 1 回到快照1
        history.restore(doc, 0);
        check("A0".equals(doc.get("A")) && "B0".equals(doc.get("B"))
                        && "C0".equals(doc.get("C")) && "D0".equals(doc.get("D")),
                "restore(doc,0) 应回到初始状态: " + doc.view());
        check(fieldOrder(doc).equals(Arrays.asList("A", "B", "C", "D")),
                "字段 key 顺序应稳定: " + fieldOrder(doc));
        System.out.println("restore(0): " + doc.view());

        history.restore(doc, 1);
        check("A2".equals(doc.get("A")) && "B1".equals(doc.get("B"))
                        && "C1".equals(doc.get("C")) && "D1".equals(doc.get("D")),
                "restore(doc,1) 应回到快照1状态: " + doc.view());
        System.out.println("restore(1): " + doc.view());

        // 第二次提交，验证多步历史与 reverse
        doc.set("B", "B2");
        doc.set("A", "A3");
        IncrementalMemento m2 = doc.commit("李四");
        history.record(m2);
        check(m2.size() == 2, "第二次快照应有 2 条变更");
        check(history.steps() == 2, "历史应有 2 步");
        System.out.println("提交快照2: " + m2);

        history.restore(doc, 2);
        check("A3".equals(doc.get("A")) && "B2".equals(doc.get("B"))
                        && "C1".equals(doc.get("C")) && "D1".equals(doc.get("D")),
                "restore(doc,2) 应依次应用两步快照: " + doc.view());
        check(fieldOrder(doc).equals(Arrays.asList("A", "B", "C", "D")),
                "多步恢复后 key 顺序仍稳定: " + fieldOrder(doc));
        System.out.println("restore(2): " + doc.view());

        // revert 按步骤倒序、快照内倒序回退
        doc.revert(m2);
        check("A2".equals(doc.get("A")) && "B1".equals(doc.get("B")),
                "revert(m2) 应回到快照1状态: " + doc.view());
        doc.revert(m1);
        check("A0".equals(doc.get("A")) && "B0".equals(doc.get("B"))
                        && "C0".equals(doc.get("C")) && "D0".equals(doc.get("D")),
                "继续 revert(m1) 应回到初始状态: " + doc.view());
        System.out.println("连续 revert(m2)/revert(m1) 回退正确: " + doc.view());

        // 同一字段多次变更：合并后 revert 回到最早 oldValue
        IncrementalMemento merged = new IncrementalMemento("合并测试", 1L);
        merged.add(new FieldChange("A", "A0", "A1"));
        merged.add(new FieldChange("A", "A1", "A2"));
        check(merged.size() == 1 && "A0".equals(merged.getChanges().get(0).getOldValue())
                        && "A2".equals(merged.getChanges().get(0).getNewValue()),
                "同一字段多次变更应合并");
        Document single = new Document(Collections.singletonMap("A", "A0"));
        single.apply(merged);
        check("A2".equals(single.get("A")), "apply 后应为末次值 A2");
        single.revert(merged);
        check("A0".equals(single.get("A")), "revert 后应回到首次 oldValue A0");
        System.out.println("同字段合并/apply/revert 验证通过: " + merged);

        // 非法 step 与只读 view
        try {
            history.restore(doc, 3);
            throw new AssertionError("越界 step 应抛 IllegalArgumentException");
        } catch (IllegalArgumentException expected) {
            check(expected.getMessage().contains("越界"), "异常应说明 step 越界");
        }
        try {
            doc.view().put("Z", "Z");
            throw new AssertionError("view() 应返回只读视图");
        } catch (UnsupportedOperationException expected) {
            // 预期
        }
        System.out.println("[PASS] 18-3 增量备忘录全部验收项通过");
    }

    private static java.util.List<String> changesOrder(IncrementalMemento m) {
        java.util.List<String> fields = new ArrayList<String>();
        for (FieldChange change : m.getChanges()) {
            fields.add(change.getField());
        }
        return fields;
    }

    private static java.util.List<String> fieldOrder(Document doc) {
        return new ArrayList<String>(doc.view().keySet());
    }

    private static void check(boolean condition, String message) {
        if (!condition) {
            throw new AssertionError(message);
        }
    }
}
