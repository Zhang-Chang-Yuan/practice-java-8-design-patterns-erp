# 14-1 库存调整命令与撤销

| 项目 | 内容 |
| --- | --- |
| 题号 | 14-1 |
| 设计模式 | 命令模式（Command） |
| 难度 | 基础 |
| 建议用时 | 30 分钟 |
| 运行环境 | JDK 8，无数据库、无第三方依赖 |

## 1. 业务背景

仓管盘点后会调整库存（盘盈/盘亏）。现在直接改 Map，改错了没法回滚，也查不到谁在什么时候改了多少。审计要求所有调整可追溯、可撤销。

## 2. 功能需求

1. `Command` 接口：`void execute()`、`void undo()`、`String description()`。
2. `StockReceiver`：内存库存 Map，`int get(item)`、`void adjust(item, delta)`、`Map snapshot()`。
3. `AdjustStockCommand`：构造时传 receiver + item + delta + 操作人；execute 记录执行前数量（用于 undo）。
4. `CommandInvoker`：`execute(Command)` 执行并压栈，`undoLast()` 弹出并撤销，`history()` 返回描述列表。
5. `Demo`：三次调整（+10、-5、+3）+ 两次撤销，每步打印库存与历史。

## 3. 代码骨架

方法体全部是 `TODO`，需要你自己补全；类名、方法签名可以按需增删，但请不要把模式角色写丢。

| 类型 | 形态 | 职责 |
| --- | --- | --- |
| `Command` | 接口 | 命令 |
| `StockReceiver` | 类 | 库存（接收者） |
| `AdjustStockCommand` | 类 | 调整库存命令 |
| `CommandInvoker` | 类 | 调用者（历史栈） |
| `Demo` | 类 | 本题的演示入口，验收清单里的场景都在这里跑出来 |

目录结构：

```
01-inventory-adjustment-command-and-undo/
├── README.md
├── run.sh
└── src/main/java/erp/command/p1/
    ├── AdjustStockCommand.java
    ├── Command.java
    ├── CommandInvoker.java
    ├── Demo.java
    └── StockReceiver.java
```

## 4. 数据与运行

本题不依赖外部文件，样例数据直接写死在 Java 源码里（见 `Demo` 或常量类）。

```bash
# 先进入本题目录（就是 README 所在的这一层）
./run.sh
```

运行后按 `Demo` 里打印的顺序核对结果；建议在 `Demo` 里至少覆盖正常流程 + 1 个异常分支。

## 5. 验收清单

- [ ] 三次调整后库存为 108，两次撤销后为 103
- [ ] `undoLast` 在栈空时返回 false 而不抛异常
- [ ] `undo` 用记录的前值恢复，不受后续调整影响（Demo 里验证）
- [ ] `description()` 含操作人与变动量

## 6. 设计提示

- undo 要存'执行前的值'而不是简单地反向 adjust，否则中间有其它调整时会算错。
- `Deque` 比 `Stack` 更推荐（`Stack` 是同步的老类）。

## 7. 常见错误（自查）

- `undo` 里直接 `adjust(item, -delta)`，如果中间有人改过库存，结果就错了。
- 命令执行失败也压栈，撤销时把没生效的操作又撤一次。

## 8. 加分项

- 加 `Redo`：撤销后再执行一次。

## 9. 提交与评审

完成后把 `src` 目录（或整个题目文件夹）发给我，我会按下面 5 个维度评分并给出改进建议：

| 维度 | 权重 | 关注点 |
| --- | --- | --- |
| 模式落地准确性 | 30 | 角色是否齐备、职责是否与 GoF 意图一致、有没有"为了用而用" |
| 职责划分 | 20 | 类间耦合、单一职责、依赖倒置 |
| 扩展性 | 20 | 新增一种实现/规则时是否需要改动已有代码（开闭原则） |
| 边界与健壮性 | 15 | 空值、并发、异常、非法输入 |
| 代码风格 | 15 | 命名、常量、Javadoc、日志 |
