# 15-3 库存预警规则引擎（算术 + 优先级）

| 项目 | 内容 |
| --- | --- |
| 题号 | 15-3 |
| 设计模式 | 解释器模式（Interpreter） |
| 难度 | 综合 |
| 建议用时 | 80 分钟 |
| 运行环境 | JDK 8，无数据库、无第三方依赖 |

## 1. 业务背景

每个仓库可以配不同的预警规则：`available < safetyStock * 1.2 + pendingOut`、`daysOfSupply < 7 and turnover < 2`。规则里有变量、四则运算、比较和布尔组合，运营要自己在页面上改。

## 2. 功能需求

1. 统一 `Node` 接口：`BigDecimal number(Context ctx)`、`boolean bool(Context ctx)`（不符合类型的调用抛 `UnsupportedOperationException`）。
2. 节点：`NumberNode`、`VariableNode`、`ArithNode`（+ - * /）、`CompareNode`、`LogicalNode`（and/or/not）。
3. `RuleParser`：递归下降，优先级从低到高：or → and → 比较 → 加减 → 乘除 → 括号/原子。
4. `Context`：变量表 `Map<String, BigDecimal>`，未知变量抛 `IllegalArgumentException`。除零要抛清晰异常。
5. `Demo`：解析两条规则，对 3 个仓库求值，打印每个仓库是否预警。

## 3. 代码骨架

方法体全部是 `TODO`，需要你自己补全；类名、方法签名可以按需增删，但请不要把模式角色写丢。

| 类型 | 形态 | 职责 |
| --- | --- | --- |
| `Context` | 类 | 求值上下文 |
| `Node` | 接口 | 表达式节点 |
| `NumberNode` | 类 | 数字字面量 |
| `VariableNode` | 类 | 变量 |
| `ArithNode` | 类 | 四则运算 |
| `CompareNode` | 类 | 比较运算（返回布尔） |
| `LogicalNode` | 类 | 逻辑运算（and/or/not） |
| `RuleParser` | 类 | 规则解析器 |
| `Demo` | 类 | 本题的演示入口，验收清单里的场景都在这里跑出来 |

目录结构：

```
03-inventory-alert-rule-engine-arithmetic-and-precedence/
├── README.md
├── run.sh
└── src/main/java/erp/interpreter/p3/
    ├── ArithNode.java
    ├── CompareNode.java
    ├── Context.java
    ├── Demo.java
    ├── LogicalNode.java
    ├── Node.java
    ├── NumberNode.java
    ├── RuleParser.java
    └── VariableNode.java
```

## 4. 数据与运行

本题不依赖外部文件，样例数据直接写死在 Java 源码里（见 `Demo` 或常量类）。

```bash
# 先进入本题目录（就是 README 所在的这一层）
./run.sh
```

运行后按 `Demo` 里打印的顺序核对结果；建议在 `Demo` 里至少覆盖正常流程 + 1 个异常分支。

## 5. 验收清单

- [ ] `available < safetyStock * 1.2 + pendingOut` 求值正确（先乘后加再比较）
- [ ] `daysOfSupply < 7 and turnover < 2` 正确求值
- [ ] 括号能改变结果：`(a + b) * 2` 与 `a + b * 2` 不同
- [ ] 未知变量抛 IllegalArgumentException 且消息含变量名
- [ ] 除零抛异常且消息含原表达式

## 6. 设计提示

- 优先级本质是'函数调用层次'：parseOr 里调 parseAnd，parseAnd 里调 parseCompare……最底层处理括号和原子。
- tokenize 时先匹配两字符运算符（`<=`、`>=`、`!=`），否则会被拆成两个 token。

## 7. 常见错误（自查）

- 所有二元运算都用同一个 parse 层级，`1 + 2 * 3` 算成 9。
- `parse` 结束后不检查 `pos == tokens.size()`，多余 token 被静默忽略。

## 8. 加分项

- 给规则加缓存：同一个表达式字符串只解析一次（`Map<String, Node>`）。

## 9. 提交与评审

完成后把 `src` 目录（或整个题目文件夹）发给我，我会按下面 5 个维度评分并给出改进建议：

| 维度 | 权重 | 关注点 |
| --- | --- | --- |
| 模式落地准确性 | 30 | 角色是否齐备、职责是否与 GoF 意图一致、有没有"为了用而用" |
| 职责划分 | 20 | 类间耦合、单一职责、依赖倒置 |
| 扩展性 | 20 | 新增一种实现/规则时是否需要改动已有代码（开闭原则） |
| 边界与健壮性 | 15 | 空值、并发、异常、非法输入 |
| 代码风格 | 15 | 命名、常量、Javadoc、日志 |
