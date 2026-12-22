# 10-2 月结门面：编排与反向补偿

| 项目 | 内容 |
| --- | --- |
| 题号 | 10-2 |
| 设计模式 | 外观模式（Facade） |
| 难度 | 进阶 |
| 建议用时 | 60 分钟 |
| 运行环境 | JDK 8，无数据库、无第三方依赖 |

## 1. 业务背景

月结要按顺序调 6 个系统：计提折旧、结转成本、生成凭证、银行对账、出报表、锁账。任何一步失败都要回滚前面已做的动作——但这些系统都是远程接口，没有数据库事务可用，只能靠'反向补偿'。

## 2. 功能需求

1. `MonthEndFacade.run(String period)` 返回 `CloseResult`（成功步骤列表、失败步骤、补偿结果、总耗时）。
2. 子系统统一抽象 `CloseStep`：`String name()`、`void execute(String period)`、`void compensate(String period)`。
3. 门面按注册顺序执行，失败时**倒序**调用已成功步骤的 `compensate`；补偿本身失败要记录但不中断（best effort）。
4. 支持 `dryRun`：只校验参数与前置条件，不真正执行。
5. `Demo`：第 4 步（银行对账）故意失败，验证前 3 步被补偿；再演示补偿本身也失败时的结果。

## 3. 代码骨架

方法体全部是 `TODO`，需要你自己补全；类名、方法签名可以按需增删，但请不要把模式角色写丢。

| 类型 | 形态 | 职责 |
| --- | --- | --- |
| `CloseStep` | 接口 | 月结步骤（子系统统一抽象） |
| `CloseResult` | 类 | 月结结果 |
| `DepreciationStep` | 类 | 计提折旧（子系统） |
| `CostCarryStep` | 类 | 结转成本（子系统） |
| `LedgerStep` | 类 | 生成凭证（子系统） |
| `BankReconcileStep` | 类 | 银行对账（子系统，可配置为失败） |
| `MonthEndFacade` | 类 | 月结门面 |
| `Demo` | 类 | 本题的演示入口，验收清单里的场景都在这里跑出来 |

目录结构：

```
02-month-end-closing-facade-orchestration-and-compensation/
├── README.md
├── run.sh
└── src/main/java/erp/facade/p2/
    ├── BankReconcileStep.java
    ├── CloseResult.java
    ├── CloseStep.java
    ├── CostCarryStep.java
    ├── Demo.java
    ├── DepreciationStep.java
    ├── LedgerStep.java
    └── MonthEndFacade.java
```

## 4. 数据与运行

本题不依赖外部文件，样例数据直接写死在 Java 源码里（见 `Demo` 或常量类）。

```bash
# 先进入本题目录（就是 README 所在的这一层）
./run.sh
```

运行后按 `Demo` 里打印的顺序核对结果；建议在 `Demo` 里至少覆盖正常流程 + 1 个异常分支。

## 5. 验收清单

- [ ] 第 4 步失败后，前 3 步的 `compensate` 被倒序调用（打印顺序为 3→2→1）
- [ ] 补偿抛异常时后续补偿仍会执行，且结果里记录了补偿失败
- [ ] `dryRun` 模式下 `execute` 一次都没被调用
- [ ] `CloseResult.toString()` 能一眼看出卡在哪一步
- [ ] `run` 返回而不抛异常（失败信息在结果对象里）

## 6. 设计提示

- 补偿要倒序，因为业务动作有依赖（先结转成本才能出凭证）。
- 补偿用独立的 try/catch 包住每一步，否则一个补偿失败会让整轮补偿中断。

## 7. 常见错误（自查）

- 失败后正序补偿，冲销顺序错了。
- 把补偿异常往外抛，结果对象拿不到，运维不知道到底补偿了几步。

## 8. 加分项

- 给步骤加超时控制（`ExecutorService` + `Future.get(timeout)`）。

## 9. 提交与评审

完成后把 `src` 目录（或整个题目文件夹）发给我，我会按下面 5 个维度评分并给出改进建议：

| 维度 | 权重 | 关注点 |
| --- | --- | --- |
| 模式落地准确性 | 30 | 角色是否齐备、职责是否与 GoF 意图一致、有没有"为了用而用" |
| 职责划分 | 20 | 类间耦合、单一职责、依赖倒置 |
| 扩展性 | 20 | 新增一种实现/规则时是否需要改动已有代码（开闭原则） |
| 边界与健壮性 | 15 | 空值、并发、异常、非法输入 |
| 代码风格 | 15 | 命名、常量、Javadoc、日志 |
