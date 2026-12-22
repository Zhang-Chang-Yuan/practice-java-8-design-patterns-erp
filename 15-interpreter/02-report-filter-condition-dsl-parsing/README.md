# 15-2 报表过滤条件 DSL 解析

| 项目 | 内容 |
| --- | --- |
| 题号 | 15-2 |
| 设计模式 | 解释器模式（Interpreter） |
| 难度 | 进阶 |
| 建议用时 | 70 分钟 |
| 运行环境 | JDK 8，无数据库、无第三方依赖 |

## 1. 业务背景

报表要支持用户输入过滤条件 `amount > 1000 and status in (PAID, SHIPPED)`，现在只能选固定的几个下拉框，销售天天提需求。要做一个能解析字符串条件的小 DSL。

## 2. 功能需求

1. `Condition` 接口：`boolean test(Map<String, Object> row)`、`String toString()`。
2. 终结符：`CompareCondition`（>`>=`<`<=`=`!=`，支持数值/字符串/日期）、`InCondition`（`in (A,B)`）。
3. 非终结符：`AndCondition`、`OrCondition`。
4. `ConditionParser.parse(String expr)`：手写递归下降，支持 AND/OR（AND 优先级高于 OR）与括号。
5. `Demo`：解析 3 条表达式并对 `data/orders.csv` 过滤，打印命中行数与第一条。

## 3. 代码骨架

方法体全部是 `TODO`，需要你自己补全；类名、方法签名可以按需增删，但请不要把模式角色写丢。

| 类型 | 形态 | 职责 |
| --- | --- | --- |
| `Condition` | 接口 | 条件 |
| `CompareCondition` | 类 | 比较条件 |
| `InCondition` | 类 | in 条件 |
| `AndCondition` | 类 | 与 |
| `OrCondition` | 类 | 或 |
| `ConditionParser` | 类 | 递归下降解析器 |
| `Demo` | 类 | 本题的演示入口，验收清单里的场景都在这里跑出来 |

目录结构：

```
02-report-filter-condition-dsl-parsing/
├── README.md
├── data/
│   └── orders.csv
├── run.sh
└── src/main/java/erp/interpreter/p2/
    ├── AndCondition.java
    ├── CompareCondition.java
    ├── Condition.java
    ├── ConditionParser.java
    ├── Demo.java
    ├── InCondition.java
    └── OrCondition.java
```

## 4. 数据与运行

本题数据放在 `data/` 下，用文件读写实现（不涉及数据库）：

- `data/orders.csv`：题目自带样例数据，读取时用相对路径即可（`run.sh` 已 `cd` 到题目目录）。

```bash
# 先进入本题目录（就是 README 所在的这一层）
./run.sh
```

运行后按 `Demo` 里打印的顺序核对结果；建议在 `Demo` 里至少覆盖正常流程 + 1 个异常分支。

## 5. 验收清单

- [ ] `amount > 1000 and status in (PAID,SHIPPED)` 命中 SO001/SO003/SO005
- [ ] `(status = PAID or status = SHIPPED) and amount < 1000` 命中 SO002
- [ ] AND 优先级高于 OR：`a or b and c` 解析为 `a or (b and c)`（用 toString 验证）
- [ ] 括号能改变优先级
- [ ] 非法表达式抛 `IllegalArgumentException` 且消息指出位置或 token

## 6. 设计提示

- 递归下降的套路：`parseOr -> parseAnd -> parsePrimary`，每个方法消费自己能吃的 token 后返回。
- tokenize 时把 `(`, `)`, `,` 当作独立 token，后面解析会省很多事。

## 7. 常见错误（自查）

- 用 `split(" ")` 分词，`in (PAID,` 会被当成一个 token，解析直接崩。
- `parseAnd` 里没有循环，只能解析两个条件，三个条件就报错。

## 8. 加分项

- 支持 `between 100 and 200`（注意 and 会被误当逻辑运算符，需要看上下文）。

## 9. 提交与评审

完成后把 `src` 目录（或整个题目文件夹）发给我，我会按下面 5 个维度评分并给出改进建议：

| 维度 | 权重 | 关注点 |
| --- | --- | --- |
| 模式落地准确性 | 30 | 角色是否齐备、职责是否与 GoF 意图一致、有没有"为了用而用" |
| 职责划分 | 20 | 类间耦合、单一职责、依赖倒置 |
| 扩展性 | 20 | 新增一种实现/规则时是否需要改动已有代码（开闭原则） |
| 边界与健壮性 | 15 | 空值、并发、异常、非法输入 |
| 代码风格 | 15 | 命名、常量、Javadoc、日志 |
