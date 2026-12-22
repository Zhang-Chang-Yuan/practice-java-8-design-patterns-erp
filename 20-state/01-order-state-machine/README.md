# 20-1 订单状态机

| 项目 | 内容 |
| --- | --- |
| 题号 | 20-1 |
| 设计模式 | 状态模式（State） |
| 难度 | 基础 |
| 建议用时 | 35 分钟 |
| 运行环境 | JDK 8，无数据库、无第三方依赖 |

## 1. 业务背景

订单有 待付款/已付款/已发货/已完成/已取消 五个状态，每个状态能做什么不一样（待付款能取消、能付款，已发货不能取消）。现在用 String 状态 + 一堆 if，改一处漏一处，线上出现'已发货订单被取消'的事故。

## 2. 功能需求

1. `OrderState` 接口：`pay/ship/cancel/complete`（不允许的操作抛 `IllegalStateException`）、`String name()`、`Set<String> allowedActions()`。
2. 五个状态类：`PendingPaymentState`、`PaidState`、`ShippedState`、`CompletedState`、`CancelledState`。
3. `Order`（Context）：持有当前状态，四个动作方法委托给状态；状态切换时打印 `旧状态 -> 新状态`。
4. 非法操作异常消息必须含'当前状态、操作、允许的操作列表'。
5. `Demo`：走一遍正常流程（付款→发货→完成）+ 两次非法操作（已发货取消、已完成付款）。

## 3. 代码骨架

方法体全部是 `TODO`，需要你自己补全；类名、方法签名可以按需增删，但请不要把模式角色写丢。

| 类型 | 形态 | 职责 |
| --- | --- | --- |
| `OrderState` | 接口 | 订单状态 |
| `PendingPaymentState` | 类 | 待付款 |
| `PaidState` | 类 | 已付款 |
| `ShippedState` | 类 | 已发货 |
| `CompletedState` | 类 | 已完成 |
| `CancelledState` | 类 | 已取消 |
| `Order` | 类 | 订单（Context） |
| `Demo` | 类 | 本题的演示入口，验收清单里的场景都在这里跑出来 |

目录结构：

```
01-order-state-machine/
├── README.md
├── run.sh
└── src/main/java/erp/state/p1/
    ├── CancelledState.java
    ├── CompletedState.java
    ├── Demo.java
    ├── Order.java
    ├── OrderState.java
    ├── PaidState.java
    ├── PendingPaymentState.java
    └── ShippedState.java
```

## 4. 数据与运行

本题不依赖外部文件，样例数据直接写死在 Java 源码里（见 `Demo` 或常量类）。

```bash
# 先进入本题目录（就是 README 所在的这一层）
./run.sh
```

运行后按 `Demo` 里打印的顺序核对结果；建议在 `Demo` 里至少覆盖正常流程 + 1 个异常分支。

## 5. 验收清单

- [ ] 正常流程 待付款→已付款→已发货→已完成
- [ ] 已发货时 cancel 抛异常，消息含当前状态与允许动作
- [ ] 已完成时 pay 抛异常
- [ ] `allowedActions()` 与实际允许的操作一致（Demo 打印对照）
- [ ] `Order` 里没有 `if (status.equals(...))`

## 6. 设计提示

- 状态类里 `order.setState(new PaidState())`，转换由状态自己决定，Context 只做委托。
- `allowedActions()` 不是为了好看——异常消息和前端按钮显隐都要用它。

## 7. 常见错误（自查）

- 状态类里直接改 `order` 的私有状态字段，绕过 setState 的日志。
- 所有状态共用同一个单例实例（无状态可以），但别在状态里存订单数据。

## 8. 加分项

- 加 `returned`（退货）状态，并画出完整状态图写在 README 里。

## 9. 提交与评审

完成后把 `src` 目录（或整个题目文件夹）发给我，我会按下面 5 个维度评分并给出改进建议：

| 维度 | 权重 | 关注点 |
| --- | --- | --- |
| 模式落地准确性 | 30 | 角色是否齐备、职责是否与 GoF 意图一致、有没有"为了用而用" |
| 职责划分 | 20 | 类间耦合、单一职责、依赖倒置 |
| 扩展性 | 20 | 新增一种实现/规则时是否需要改动已有代码（开闭原则） |
| 边界与健壮性 | 15 | 空值、并发、异常、非法输入 |
| 代码风格 | 15 | 命名、常量、Javadoc、日志 |
