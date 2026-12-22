# 17-2 出货流程协调者（WMS/MES/财务）

| 项目 | 内容 |
| --- | --- |
| 题号 | 17-2 |
| 设计模式 | 中介者模式（Mediator） |
| 难度 | 进阶 |
| 建议用时 | 55 分钟 |
| 运行环境 | JDK 8，无数据库、无第三方依赖 |

## 1. 业务背景

出库要走三个系统：WMS 拣货出库 → MES 扣减线边库存并回报 → 财务按出库单生成应收。现在三方互相直连，任意一方改接口要改另外两家。

## 2. 功能需求

1. `ShipmentMediator` 接口：`ShipmentResult ship(ShipmentOrder order)`，内部协调三个系统。
2. `SubSystem` 抽象：name + mediator 引用（子系统之间不互相引用）。
3. 三个子系统：`WmsSystem`（拣货、出库，可能库存不足）、`MesSystem`（扣线边库存，可能物料未上线）、`FinanceSystem`（生成应收）。
4. `ShipmentCoordinator`（具体中介者）：按顺序调用三个子系统，任一步失败要调用前面已成功子系统的 `rollback(order)` 并返回失败原因。
5. `Demo`：正常出库、WMS 库存不足、MES 未上线三个场景。

## 3. 代码骨架

方法体全部是 `TODO`，需要你自己补全；类名、方法签名可以按需增删，但请不要把模式角色写丢。

| 类型 | 形态 | 职责 |
| --- | --- | --- |
| `ShipmentOrder` | 类 | 出库单 |
| `ShipmentResult` | 类 | 出库结果 |
| `ShipmentMediator` | 接口 | 出库中介者 |
| `SubSystem` | 抽象类 | 子系统基类（只认识中介者） |
| `WmsSystem` | 类 | WMS（拣货出库） |
| `MesSystem` | 类 | MES（扣线边库存） |
| `FinanceSystem` | 类 | 财务（生成应收） |
| `ShipmentCoordinator` | 类 | 出库协调者（具体中介者） |
| `Demo` | 类 | 本题的演示入口，验收清单里的场景都在这里跑出来 |

目录结构：

```
02-shipment-process-coordinator-wms-mes-finance/
├── README.md
├── run.sh
└── src/main/java/erp/mediator/p2/
    ├── Demo.java
    ├── FinanceSystem.java
    ├── MesSystem.java
    ├── ShipmentCoordinator.java
    ├── ShipmentMediator.java
    ├── ShipmentOrder.java
    ├── ShipmentResult.java
    ├── SubSystem.java
    └── WmsSystem.java
```

## 4. 数据与运行

本题不依赖外部文件，样例数据直接写死在 Java 源码里（见 `Demo` 或常量类）。

```bash
# 先进入本题目录（就是 README 所在的这一层）
./run.sh
```

运行后按 `Demo` 里打印的顺序核对结果；建议在 `Demo` 里至少覆盖正常流程 + 1 个异常分支。

## 5. 验收清单

- [ ] 正常出库三步都执行，结果里 3 个 step
- [ ] WMS 库存不足时后续系统不执行，结果是失败
- [ ] MES 失败时 WMS 的 rollback 被调用（库存恢复）
- [ ] 三个子系统之间没有互相引用（只依赖 mediator 接口）
- [ ] `ShipmentCoordinator` 增删子系统不需要改任何子系统类

## 6. 设计提示

- 中介者这里同时承担了'编排 + 回滚'，所以顺序信息只能放在中介者里。
- 子系统构造时传入 mediator，虽然本题它们不主动调，但这个依赖是中介者模式的标志。

## 7. 常见错误（自查）

- 子系统里直接 `new FinanceSystem()`，又变成网状。
- 失败后回滚顺序写正序，导致依赖倒挂。

## 8. 加分项

- 把 `List<SubSystem>` 换成带超时的执行，模拟远程调用。

## 9. 提交与评审

完成后把 `src` 目录（或整个题目文件夹）发给我，我会按下面 5 个维度评分并给出改进建议：

| 维度 | 权重 | 关注点 |
| --- | --- | --- |
| 模式落地准确性 | 30 | 角色是否齐备、职责是否与 GoF 意图一致、有没有"为了用而用" |
| 职责划分 | 20 | 类间耦合、单一职责、依赖倒置 |
| 扩展性 | 20 | 新增一种实现/规则时是否需要改动已有代码（开闭原则） |
| 边界与健壮性 | 15 | 空值、并发、异常、非法输入 |
| 代码风格 | 15 | 命名、常量、Javadoc、日志 |
