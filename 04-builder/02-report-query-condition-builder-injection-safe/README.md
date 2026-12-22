# 04-2 报表查询条件构建器（防注入）

| 项目 | 内容 |
| --- | --- |
| 题号 | 04-2 |
| 设计模式 | 建造者模式（Builder） |
| 难度 | 进阶 |
| 建议用时 | 45 分钟 |
| 运行环境 | JDK 8，无数据库、无第三方依赖 |

## 1. 业务背景

报表模块要按任意组合条件查单据（日期区间、供应商、状态 in (...)、金额 between）。以前用字符串直接拼 SQL，出过一次 `' OR 1=1 --` 的事故，被安全部门通报。现在要求所有值都走 `?` 占位符，且参数顺序必须和占位符严格一致。

## 2. 功能需求

1. `Query` 不可变：`sql` + `List<Object> params`，提供 getter（params 返回只读视图）。
2. `QueryBuilder.table("po_order")` 起步，支持 `select(String cols)`、`eq(col, val)`、`ge/le`、`between(col, from, to)`、`in(col, List)`、`like(col, val)`、`orderBy(col, asc)`、`limit(n)`。
3. 每个条件追加一个 `?` 并把值按顺序放进 `params`；无任何条件时生成 `select * from 表`（不加 where）。
4. `in` 传空集合时：忽略该条件（并在 Javadoc 写明这个决定），不允许生成 `in ()` 这种非法 SQL。
5. `build()` 时若 `orderBy` 未设置，默认按 `id desc`。
6. 值绝不能出现在 SQL 字符串里（自查：`sql` 中不应出现单引号）。

## 3. 代码骨架

方法体全部是 `TODO`，需要你自己补全；类名、方法签名可以按需增删，但请不要把模式角色写丢。

| 类型 | 形态 | 职责 |
| --- | --- | --- |
| `Query` | 类（final） | 查询对象（SQL + 参数） |
| `QueryBuilder` | 类 | 查询条件构建器 |
| `Demo` | 类 | 本题的演示入口，验收清单里的场景都在这里跑出来 |

目录结构：

```
02-report-query-condition-builder-injection-safe/
├── README.md
├── run.sh
└── src/main/java/erp/builder/p2/
    ├── Demo.java
    ├── Query.java
    └── QueryBuilder.java
```

## 4. 数据与运行

本题不依赖外部文件，样例数据直接写死在 Java 源码里（见 `Demo` 或常量类）。

```bash
# 先进入本题目录（就是 README 所在的这一层）
./run.sh
```

运行后按 `Demo` 里打印的顺序核对结果；建议在 `Demo` 里至少覆盖正常流程 + 1 个异常分支。

## 5. 验收清单

- [ ] 三个条件 + 一个 between + 一个 in 生成的 SQL 里 `?` 数量与 `params.size()` 相等
- [ ] `sql` 中不出现单引号，攻击串 `' OR 1=1 --` 只出现在 params 里
- [ ] `in` 空集合不产生 `in ()`
- [ ] 未设置 orderBy 时默认 `order by id desc`
- [ ] 表名传 `po_order; drop table` 被拒绝

## 6. 设计提示

- 条件拼接可以统一走 `private void addCondition(String expr, Object... values)`，避免每个方法重复。
- `in` 的占位符用 `Collections.nCopies(n, "?")` + `String.join` 生成。

## 7. 常见错误（自查）

- `between` 只加一个 `?`，参数错位，查询结果莫名其妙。
- `like` 把 `%` 拼进 SQL（`like '%?%'`），占位符就失效了。

## 8. 加分项

- 加 `or(...)` 支持括号分组，体会 builder 处理嵌套结构的难点。

## 9. 提交与评审

完成后把 `src` 目录（或整个题目文件夹）发给我，我会按下面 5 个维度评分并给出改进建议：

| 维度 | 权重 | 关注点 |
| --- | --- | --- |
| 模式落地准确性 | 30 | 角色是否齐备、职责是否与 GoF 意图一致、有没有"为了用而用" |
| 职责划分 | 20 | 类间耦合、单一职责、依赖倒置 |
| 扩展性 | 20 | 新增一种实现/规则时是否需要改动已有代码（开闭原则） |
| 边界与健壮性 | 15 | 空值、并发、异常、非法输入 |
| 代码风格 | 15 | 命名、常量、Javadoc、日志 |
