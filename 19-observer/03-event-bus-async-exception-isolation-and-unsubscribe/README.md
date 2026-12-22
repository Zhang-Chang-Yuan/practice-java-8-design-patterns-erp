# 19-3 事件总线（异步 + 异常隔离 + 取消订阅）

| 项目 | 内容 |
| --- | --- |
| 题号 | 19-3 |
| 设计模式 | 观察者模式（Observer） |
| 难度 | 综合 |
| 建议用时 | 70 分钟 |
| 运行环境 | JDK 8，无数据库、无第三方依赖 |

## 1. 业务背景

下单成功要触发 8 个后续动作（积分、优惠券、推荐、报表、风控、消息、库存、审计）。其中一个抛异常不能影响其它，还要能异步执行不拖慢下单接口。现在的代码是一串 try-catch，越写越长。

## 2. 功能需求

1. `EventListener` 接口：`void onEvent(Object event)`、`String name()`。
2. `EventBus`：`subscribe(Class<?> eventType, EventListener)`、`unsubscribe`、`publish(Object event)`；支持同步/异步两种模式。
3. 分发时按事件类型的**精确匹配**（注释说明为什么不做父类匹配，以及要支持该怎么做）。
4. 异常隔离：单个监听器抛异常只记录日志（含监听器名与异常信息），继续通知其它监听器。
5. 异步模式：内部 `ExecutorService`，`publish` 立即返回，`shutdown()` 等待所有任务结束。
6. `Demo`：3 个监听器（其中 1 个必抛异常）+ 同步/异步各跑一次，打印订阅者数量与异常隔离效果。

## 3. 代码骨架

方法体全部是 `TODO`，需要你自己补全；类名、方法签名可以按需增删，但请不要把模式角色写丢。

| 类型 | 形态 | 职责 |
| --- | --- | --- |
| `EventListener` | 接口 | 事件监听器 |
| `OrderPaidEvent` | 类 | 订单支付成功事件 |
| `EventBus` | 类 | 事件总线 |
| `PointsListener` | 类 | 积分监听器 |
| `CouponListener` | 类 | 优惠券监听器 |
| `RiskListener` | 类 | 风控监听器（故意抛异常） |
| `Demo` | 类 | 本题的演示入口，验收清单里的场景都在这里跑出来 |

目录结构：

```
03-event-bus-async-exception-isolation-and-unsubscribe/
├── README.md
├── run.sh
└── src/main/java/erp/observer/p3/
    ├── CouponListener.java
    ├── Demo.java
    ├── EventBus.java
    ├── EventListener.java
    ├── OrderPaidEvent.java
    ├── PointsListener.java
    └── RiskListener.java
```

## 4. 数据与运行

本题不依赖外部文件，样例数据直接写死在 Java 源码里（见 `Demo` 或常量类）。

```bash
# 先进入本题目录（就是 README 所在的这一层）
./run.sh
```

运行后按 `Demo` 里打印的顺序核对结果；建议在 `Demo` 里至少覆盖正常流程 + 1 个异常分支。

## 5. 验收清单

- [ ] 同步模式下 3 个监听器都执行，异常被隔离且打印了监听器名
- [ ] 异步模式下 `publish` 立即返回，`shutdown` 后 3 个监听器都执行过
- [ ] `publish` 一个没有订阅者的事件不报错
- [ ] `unsubscribe` 后不再收到事件
- [ ] `listenerCount` 在并发订阅时不出错（用 `ConcurrentHashMap` + 同步块或 CopyOnWrite）

## 6. 设计提示

- 监听器列表要用 `CopyOnWriteArrayList` 或发布时复制，否则回调里 unsubscribe 会 CME。
- 异常隔离的 catch 必须包住**每个**监听器调用，而不是整个循环。

## 7. 常见错误（自查）

- `try { for (l : list) l.onEvent(e); } catch` 把整个循环包住，一个异常后面全丢。
- 异步模式没 shutdown，Demo 结束 JVM 不退出（线程池非守护线程）。

## 8. 加分项

- 支持 `@Subscribe` 注解 + 反射自动注册，做一个极简版 Guava EventBus。

## 9. 提交与评审

完成后把 `src` 目录（或整个题目文件夹）发给我，我会按下面 5 个维度评分并给出改进建议：

| 维度 | 权重 | 关注点 |
| --- | --- | --- |
| 模式落地准确性 | 30 | 角色是否齐备、职责是否与 GoF 意图一致、有没有"为了用而用" |
| 职责划分 | 20 | 类间耦合、单一职责、依赖倒置 |
| 扩展性 | 20 | 新增一种实现/规则时是否需要改动已有代码（开闭原则） |
| 边界与健壮性 | 15 | 空值、并发、异常、非法输入 |
| 代码风格 | 15 | 命名、常量、Javadoc、日志 |
