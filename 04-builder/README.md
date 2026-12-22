# 04 建造者模式（Builder）

> 把复杂对象的构建过程与表示分离，用链式调用一步步装配，并在 build() 时统一校验。

## 角色

- Builder：声明装配步骤
- ConcreteBuilder：实现装配、提供 build()
- Director：可选，固定装配流程
- Product：构建结果（通常不可变）

## 本组三题

- **04-1 采购订单构建器**（基础，35 分钟）：`PurchaseOrder` 不可变：字段全 `final`、无 setter、构造器包级私有，只提供 getter。
- **04-2 报表查询条件构建器（防注入）**（进阶，45 分钟）：`Query` 不可变：`sql` + `List<Object> params`，提供 getter（params 返回只读视图）。
- **04-3 月结流水线构建器（Director 配方）**（综合，60 分钟）：`MonthEndStep` 接口：`String name()`、`void execute(MonthEndContext ctx)`。

## 学习建议

1. 第一题先把'不可变产品 + 链式 builder + build 校验'写顺；第二题用 builder 解决拼 SQL 这类'步骤顺序敏感'的问题；第三题加 Director，体会'同一套步骤、不同配方'。
