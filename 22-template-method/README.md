# 22 模板方法模式（Template Method）

> 在一个方法里定义算法骨架，把某些步骤延迟到子类实现；骨架固定，差异点可变。

## 角色

- AbstractClass：定义 final 模板方法与抽象步骤、钩子
- ConcreteClass：实现差异步骤

## 本组三题

- **22-1 主数据导入流程**（基础，35 分钟）：`AbstractImporter`：`public final ImportResult importFile(Path file)` 固定五步；抽象方法 `read/validate/convert/persist`，钩子 `boolean skipInvalidRows()` 默认 false。
- **22-2 单据审核流程模板**（进阶，55 分钟）：`AbstractAuditFlow`：`public final AuditResult audit(Document doc)`，五步固定；抽象 `preCheck/calculate/postAccounting`；钩子 `beforeAudit/afterAudit/needNotify()`。
- **22-3 对账流程模板（三种匹配粒度）**（综合，65 分钟）：`AbstractReconciler`：`public final ReconciliationReport run(String supplier, YearMonth period)`，五步固定。

## 学习建议

1. 关键在于'骨架不能被覆写'（模板方法要 final）与'钩子要给默认实现'。三题的差异点分别是：数据格式、单据类型、对账粒度。
