# 19-1 订单状态变更通知

| 项目 | 内容 |
| --- | --- |
| 题号 | 19-1 |
| 设计模式 | 观察者模式（Observer） |
| 难度 | 基础 |
| 建议用时 | 30 分钟 |
| 运行环境 | JDK 8，无数据库、无第三方依赖 |

## 1. 业务背景

订单状态变了要通知客户（邮件）、仓库（备货单）、财务（开票）。现在状态机里直接调三个服务，加一种通知方式就要改状态机，而且状态机还得依赖三个服务的类。

## 2. 功能需求

1. `OrderObserver` 接口：`void onStatusChanged(OrderEvent e)`、`String name()`。
2. `OrderSubject` 接口：`attach/detach/notifyAll`。
3. 三个观察者：`CustomerNotifier`（邮件）、`WarehouseNotifier`（备货单）、`FinanceNotifier`（只在 PAID 时开票）。
4. `Order` 实现 `OrderSubject`，`changeStatus(newStatus)` 触发通知；通知时遍历**副本**避免 ConcurrentModificationException。
5. `Demo`：CREATED → PAID → SHIPPED，打印各观察者收到的消息。

## 3. 代码骨架

方法体全部是 `TODO`，需要你自己补全；类名、方法签名可以按需增删，但请不要把模式角色写丢。

| 类型 | 形态 | 职责 |
| --- | --- | --- |
| `OrderEvent` | 类 | 订单事件 |
| `OrderObserver` | 接口 | 观察者 |
| `OrderSubject` | 接口 | 主题 |
| `CustomerNotifier` | 类 | 客户通知（邮件） |
| `WarehouseNotifier` | 类 | 仓库通知（备货） |
| `FinanceNotifier` | 类 | 财务通知（开票） |
| `Order` | 类 | 订单（主题实现） |
| `Demo` | 类 | 本题的演示入口，验收清单里的场景都在这里跑出来 |

目录结构：

```
01-order-status-change-notification/
├── README.md
├── run.sh
└── src/main/java/erp/observer/p1/
    ├── CustomerNotifier.java
    ├── Demo.java
    ├── FinanceNotifier.java
    ├── Order.java
    ├── OrderEvent.java
    ├── OrderObserver.java
    ├── OrderSubject.java
    └── WarehouseNotifier.java
```

## 4. 数据与运行

本题不依赖外部文件，样例数据直接写死在 Java 源码里（见 `Demo` 或常量类）。

```bash
# 先进入本题目录（就是 README 所在的这一层）
./run.sh
```

运行后按 `Demo` 里打印的顺序核对结果；建议在 `Demo` 里至少覆盖正常流程 + 1 个异常分支。

## 5. 验收清单

- [ ] CREATED→PAID 时三个观察者都收到，财务开票
- [ ] PAID→SHIPPED 时财务不再开票（状态过滤生效）
- [ ] 某个观察者在回调里 `detach` 自己不抛异常（副本遍历）
- [ ] `attach` 同一个观察者两次只通知一次
- [ ] 状态机（Order）里没有 import 任何具体观察者类

## 6. 设计提示

- `notifyAll` 一定要遍历副本，否则回调里增删观察者就 CME。
- 观察者里做'是否关心这个状态'的判断，比在主题里 if 更符合开闭原则。

## 7. 常见错误（自查）

- `observers.forEach(o -> o.onStatusChanged(e))` 里 detach，直接 CME。
- 主题里 if (status == PAID) finance.notify()，主题又变成了上帝类。

## 8. 加分项

- 加 `AsyncNotifier`：用 `ExecutorService` 异步通知，说明什么场景该异步。

## 9. 提交与评审

完成后把 `src` 目录（或整个题目文件夹）发给我，我会按下面 5 个维度评分并给出改进建议：

| 维度 | 权重 | 关注点 |
| --- | --- | --- |
| 模式落地准确性 | 30 | 角色是否齐备、职责是否与 GoF 意图一致、有没有"为了用而用" |
| 职责划分 | 20 | 类间耦合、单一职责、依赖倒置 |
| 扩展性 | 20 | 新增一种实现/规则时是否需要改动已有代码（开闭原则） |
| 边界与健壮性 | 15 | 空值、并发、异常、非法输入 |
| 代码风格 | 15 | 命名、常量、Javadoc、日志 |
