# 14-3 跨系统 Saga 补偿与断点续跑

| 项目 | 内容 |
| --- | --- |
| 题号 | 14-3 |
| 设计模式 | 命令模式（Command） |
| 难度 | 综合 |
| 建议用时 | 75 分钟 |
| 运行环境 | JDK 8，无数据库、无第三方依赖 |

## 1. 业务背景

跨系统操作（扣库存 → 扣信用额度 → 生成应收）没有数据库事务可用，只能用'命令 + 补偿'。执行到一半 JVM 挂了，第二天要靠日志手工核对；现在要求能从日志断点续跑或自动补偿。

## 2. 功能需求

1. `CompensableCommand` 接口：`String id()`、`void execute()`、`void compensate()`。
2. 三个命令：`DeductStockCommand`、`ReserveCreditCommand`、`CreateReceivableCommand`，各自有内存里的'假系统'。
3. `SagaExecutor`：顺序执行，失败时逆序 compensate；每一步的状态（PENDING/DONE/COMPENSATED/FAILED）写 `out/saga-<id>.log`（每行 `序号|命令id|状态|时间`）。
4. `resume(String sagaId)`：读日志，把状态为 DONE 但后续失败的步骤补偿掉（已 COMPENSATED 的跳过）。
5. `Demo`：第 2 步失败 → 第 1 步被补偿；再手工构造一个'卡在 DONE'的日志，演示 resume。

## 3. 代码骨架

方法体全部是 `TODO`，需要你自己补全；类名、方法签名可以按需增删，但请不要把模式角色写丢。

| 类型 | 形态 | 职责 |
| --- | --- | --- |
| `CompensableCommand` | 接口 | 可补偿命令 |
| `SagaExecutor` | 类 | Saga 执行器 |
| `DeductStockCommand` | 类 | 扣库存（子系统 A） |
| `ReserveCreditCommand` | 类 | 占信用额度（子系统 B） |
| `CreateReceivableCommand` | 类 | 生成应收（子系统 C） |
| `Demo` | 类 | 本题的演示入口，验收清单里的场景都在这里跑出来 |

目录结构：

```
03-cross-system-saga-compensation-and-resume/
├── README.md
├── run.sh
└── src/main/java/erp/command/p3/
    ├── CompensableCommand.java
    ├── CreateReceivableCommand.java
    ├── DeductStockCommand.java
    ├── Demo.java
    ├── ReserveCreditCommand.java
    └── SagaExecutor.java
```

## 4. 数据与运行

本题不依赖外部文件，样例数据直接写死在 Java 源码里（见 `Demo` 或常量类）。

```bash
# 先进入本题目录（就是 README 所在的这一层）
./run.sh
```

运行后按 `Demo` 里打印的顺序核对结果；建议在 `Demo` 里至少覆盖正常流程 + 1 个异常分支。

## 5. 验收清单

- [ ] 第 2 步失败后第 1 步被补偿，`out/saga-<id>.log` 里能看到 DONE→COMPENSATED
- [ ] 日志每行格式固定、可被解析（`split("\\|")` 能拆出 4 段）
- [ ] `resume` 只补偿 DONE 状态的步骤，已 COMPENSATED 的跳过
- [ ] 补偿命令重复调用两次结果一致（幂等）
- [ ] `run` 返回 false 而不是抛异常

## 6. 设计提示

- Saga 的补偿是'业务冲销'，不是数据库回滚，所以每个 compensate 都必须幂等。
- 日志要在'动作发生前后'都写，否则 JVM 挂在中间你无法判断到底执行没执行（本题可简化为动作后写）。

## 7. 常见错误（自查）

- 日志不 flush，JVM 挂了最后几行丢失，resume 判断错误。
- 补偿时按正序补偿，依赖关系反了。

## 8. 加分项

- 加 `SagaState` 枚举/常量类，把 PENDING/DONE 等状态集中管理，避免拼错字符串。

## 9. 提交与评审

完成后把 `src` 目录（或整个题目文件夹）发给我，我会按下面 5 个维度评分并给出改进建议：

| 维度 | 权重 | 关注点 |
| --- | --- | --- |
| 模式落地准确性 | 30 | 角色是否齐备、职责是否与 GoF 意图一致、有没有"为了用而用" |
| 职责划分 | 20 | 类间耦合、单一职责、依赖倒置 |
| 扩展性 | 20 | 新增一种实现/规则时是否需要改动已有代码（开闭原则） |
| 边界与健壮性 | 15 | 空值、并发、异常、非法输入 |
| 代码风格 | 15 | 命名、常量、Javadoc、日志 |
