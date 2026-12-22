# 19-2 安全库存告警与三级升级

| 项目 | 内容 |
| --- | --- |
| 题号 | 19-2 |
| 设计模式 | 观察者模式（Observer） |
| 难度 | 进阶 |
| 建议用时 | 55 分钟 |
| 运行环境 | JDK 8，无数据库、无第三方依赖 |

## 1. 业务背景

库存低于安全库存要告警：先站内消息，5 分钟没人处理升级为短信，再 10 分钟升级为电话。观察者要能按优先级排序、能动态上下线（夜班只留电话通道）。

## 2. 功能需求

1. `StockObserver` 接口：`int priority()`、`long delayMillis()`、`boolean supports(StockAlert a)`、`void onLowStock(StockAlert a)`。
2. `AlertDispatcher`：注册/注销观察者，按 priority 升序分发；支持'只发给还没发过的观察者'。
3. 三级观察者：`InAppObserver`(1, 0ms)、`SmsObserver`(2, 5 分钟)、`CallObserver`(3, 15 分钟)。
4. `AlertCenter`：维护未处理告警，`escalate(long nowMillis)` 找出'已经到了升级时间且未发送过'的观察者并触发。
5. `Demo`：模拟时钟 0 → 6 分钟 → 16 分钟，打印每次触发哪个通道。

## 3. 代码骨架

方法体全部是 `TODO`，需要你自己补全；类名、方法签名可以按需增删，但请不要把模式角色写丢。

| 类型 | 形态 | 职责 |
| --- | --- | --- |
| `StockAlert` | 类 | 库存告警 |
| `StockObserver` | 接口 | 告警观察者（带优先级与延迟） |
| `AlertDispatcher` | 类 | 分发器（维护观察者列表） |
| `InAppObserver` | 类 | 站内消息（优先级 1） |
| `SmsObserver` | 类 | 短信（优先级 2，5 分钟） |
| `CallObserver` | 类 | 电话（优先级 3，15 分钟） |
| `AlertCenter` | 类 | 告警中心 |
| `Demo` | 类 | 本题的演示入口，验收清单里的场景都在这里跑出来 |

目录结构：

```
02-safety-stock-alert-and-three-level-escalation/
├── README.md
├── run.sh
└── src/main/java/erp/observer/p2/
    ├── AlertCenter.java
    ├── AlertDispatcher.java
    ├── CallObserver.java
    ├── Demo.java
    ├── InAppObserver.java
    ├── SmsObserver.java
    ├── StockAlert.java
    └── StockObserver.java
```

## 4. 数据与运行

本题不依赖外部文件，样例数据直接写死在 Java 源码里（见 `Demo` 或常量类）。

```bash
# 先进入本题目录（就是 README 所在的这一层）
./run.sh
```

运行后按 `Demo` 里打印的顺序核对结果；建议在 `Demo` 里至少覆盖正常流程 + 1 个异常分支。

## 5. 验收清单

- [ ] t=0 只发站内消息
- [ ] t=6 分钟发短信（缺口 > 20% 时）
- [ ] t=16 分钟发电话（缺口 > 50% 时）
- [ ] 同一通道对同一告警只发一次
- [ ] `unregister("SMS")` 后短信通道不再触发（夜班场景）

## 6. 设计提示

- '是否该发'由观察者自己判断（delay + supports + 是否已发），发布者只管遍历。
- 时间一律用参数传入（`nowMillis`），不要在里面 `System.currentTimeMillis()`，否则没法测。

## 7. 常见错误（自查）

- 用 `Thread.sleep` 模拟时间，Demo 跑一次要 16 分钟。
- 升级逻辑写成 if-else 硬编码三级，加一级要改 AlertCenter。

## 8. 加分项

- 加 `DedupObserver`：同一物料 10 分钟内只告警一次。

## 9. 提交与评审

完成后把 `src` 目录（或整个题目文件夹）发给我，我会按下面 5 个维度评分并给出改进建议：

| 维度 | 权重 | 关注点 |
| --- | --- | --- |
| 模式落地准确性 | 30 | 角色是否齐备、职责是否与 GoF 意图一致、有没有"为了用而用" |
| 职责划分 | 20 | 类间耦合、单一职责、依赖倒置 |
| 扩展性 | 20 | 新增一种实现/规则时是否需要改动已有代码（开闭原则） |
| 边界与健壮性 | 15 | 空值、并发、异常、非法输入 |
| 代码风格 | 15 | 命名、常量、Javadoc、日志 |
