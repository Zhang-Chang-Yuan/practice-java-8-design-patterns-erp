# 15-1 促销规则表达式

| 项目 | 内容 |
| --- | --- |
| 题号 | 15-1 |
| 设计模式 | 解释器模式（Interpreter） |
| 难度 | 基础 |
| 建议用时 | 35 分钟 |
| 运行环境 | JDK 8，无数据库、无第三方依赖 |

## 1. 业务背景

运营要配"满 1000 且是新客减 100"、"金额 > 500 或 品类 = 家电 打 9 折"这类规则。硬编码写不完，写一个规则引擎又太重。先用解释器把规则做成可组合的对象。

## 2. 功能需求

1. `Expression` 接口：`boolean interpret(Condition ctx)`、`String toString()`。
2. 终结符：`AmountGreaterThan(threshold)`、`CategoryEquals(category)`、`IsNewCustomer()`。
3. 非终结符：`AndExpression(left,right)`、`OrExpression(left,right)`。
4. `RuleEngine.apply(List<Rule>, ctx)`：返回命中的规则名与优惠金额。
5. `Demo`：拼 3 条规则，用 4 组数据测试，打印哪条命中。

## 3. 代码骨架

方法体全部是 `TODO`，需要你自己补全；类名、方法签名可以按需增删，但请不要把模式角色写丢。

| 类型 | 形态 | 职责 |
| --- | --- | --- |
| `Condition` | 类 | 规则上下文 |
| `Expression` | 接口 | 表达式 |
| `AmountGreaterThan` | 类 | 金额大于 |
| `CategoryEquals` | 类 | 品类等于 |
| `IsNewCustomer` | 类 | 是否新客 |
| `AndExpression` | 类 | 与 |
| `OrExpression` | 类 | 或 |
| `Rule` | 类 | 规则（表达式 + 动作） |
| `Demo` | 类 | 本题的演示入口，验收清单里的场景都在这里跑出来 |

目录结构：

```
01-promotion-rule-expression/
├── README.md
├── run.sh
└── src/main/java/erp/interpreter/p1/
    ├── AmountGreaterThan.java
    ├── AndExpression.java
    ├── CategoryEquals.java
    ├── Condition.java
    ├── Demo.java
    ├── Expression.java
    ├── IsNewCustomer.java
    ├── OrExpression.java
    └── Rule.java
```

## 4. 数据与运行

本题不依赖外部文件，样例数据直接写死在 Java 源码里（见 `Demo` 或常量类）。

```bash
# 先进入本题目录（就是 README 所在的这一层）
./run.sh
```

运行后按 `Demo` 里打印的顺序核对结果；建议在 `Demo` 里至少覆盖正常流程 + 1 个异常分支。

## 5. 验收清单

- [ ] `toString()` 能打印成 `((金额 > 1000) AND 新客)` 这样可读的形式
- [ ] 4 组数据里恰好 2 条命中，命中金额正确
- [ ] `AndExpression` 构造时传 null 被拒绝
- [ ] 新增 `NotExpression` 只加一个类（加分）

## 6. 设计提示

- 解释器的核心是'表达式也是对象'，所以能嵌套组合。
- `toString()` 写得好，调试效率翻倍。

## 7. 常见错误（自查）

- `AmountGreaterThan` 用 `>=` 还是 `>` 没想清楚，边界数据出错。
- `interpret` 里抛异常而不是返回 false，规则链就断了。

## 8. 加分项

- 加 `NotExpression` 与 `XorExpression`。

## 9. 提交与评审

完成后把 `src` 目录（或整个题目文件夹）发给我，我会按下面 5 个维度评分并给出改进建议：

| 维度 | 权重 | 关注点 |
| --- | --- | --- |
| 模式落地准确性 | 30 | 角色是否齐备、职责是否与 GoF 意图一致、有没有"为了用而用" |
| 职责划分 | 20 | 类间耦合、单一职责、依赖倒置 |
| 扩展性 | 20 | 新增一种实现/规则时是否需要改动已有代码（开闭原则） |
| 边界与健壮性 | 15 | 空值、并发、异常、非法输入 |
| 代码风格 | 15 | 命名、常量、Javadoc、日志 |
