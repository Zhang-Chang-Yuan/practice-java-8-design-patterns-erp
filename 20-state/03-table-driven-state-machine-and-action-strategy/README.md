# 20-3 表驱动状态机 + 动作策略

| 项目 | 内容 |
| --- | --- |
| 题号 | 20-3 |
| 设计模式 | 状态模式（State） |
| 难度 | 综合 |
| 建议用时 | 75 分钟 |
| 运行环境 | JDK 8，无数据库、无第三方依赖 |

## 1. 业务背景

状态机要能配置（运营加一个'部分发货'状态不想改代码），而且同一动作在不同状态下行为不同（'取消'在待付款是直接关单，在已付款要触发退款）。硬编码的 if 已经改不动了。

## 2. 功能需求

1. `data/order-fsm.csv` 定义转换表：`from,event,to,guard,action`（guard/action 可为空）。
2. `Transition`：from、event、to、guardName、actionName。
3. `StateMachine`：从 CSV 加载 `List<Transition>`，`String fire(String current, String event, TransitionContext ctx)`；无匹配转换抛 `IllegalStateException`（消息列出当前状态可用事件）。
4. `Action` 策略接口：`void execute(TransitionContext ctx)`，实现 `RefundAction`、`ReleaseStockAction`、`NotifyAction`；通过 `Map<String, Action>` 注入，CSV 里只写名字。
5. `Guard` 校验：`boolean test(TransitionContext ctx)`，用于'已发货不能取消'这类条件；CSV 里 guard 为空表示无校验。
6. `Demo`：待付款取消（执行 releaseStock）、已付款取消（执行 refund）、非法事件三个场景。

## 3. 代码骨架

方法体全部是 `TODO`，需要你自己补全；类名、方法签名可以按需增删，但请不要把模式角色写丢。

| 类型 | 形态 | 职责 |
| --- | --- | --- |
| `Transition` | 类 | 状态转换 |
| `TransitionContext` | 类 | 转换上下文 |
| `Guard` | 接口 | 转换前置校验 |
| `Action` | 接口 | 转换后动作 |
| `RefundAction` | 类 | 退款动作 |
| `ReleaseStockAction` | 类 | 释放库存动作 |
| `NotifyAction` | 类 | 通知动作 |
| `StateMachine` | 类 | 表驱动状态机 |
| `Demo` | 类 | 本题的演示入口，验收清单里的场景都在这里跑出来 |

目录结构：

```
03-table-driven-state-machine-and-action-strategy/
├── README.md
├── data/
│   └── order-fsm.csv
├── run.sh
└── src/main/java/erp/state/p3/
    ├── Action.java
    ├── Demo.java
    ├── Guard.java
    ├── NotifyAction.java
    ├── RefundAction.java
    ├── ReleaseStockAction.java
    ├── StateMachine.java
    ├── Transition.java
    └── TransitionContext.java
```

## 4. 数据与运行

本题数据放在 `data/` 下，用文件读写实现（不涉及数据库）：

- `data/order-fsm.csv`：题目自带样例数据，读取时用相对路径即可（`run.sh` 已 `cd` 到题目目录）。

```bash
# 先进入本题目录（就是 README 所在的这一层）
./run.sh
```

运行后按 `Demo` 里打印的顺序核对结果；建议在 `Demo` 里至少覆盖正常流程 + 1 个异常分支。

## 5. 验收清单

- [ ] 待付款取消执行 releaseStock，已付款取消执行 refund（Demo 打印不同动作）
- [ ] `guard=never` 的转换被拒绝，消息说明 guard 失败
- [ ] 非法事件抛异常并列出当前状态可用事件（如 pay/ship/cancel）
- [ ] 新增一个状态只需要改 CSV，不改 Java 代码（加分：真的加一条演示）
- [ ] CSV 里 action 名写错时，加载阶段就能发现（在 load 里校验）

## 6. 设计提示

- 表驱动的核心是'把 if 变成数据'：`List<Transition>` + `Map<String, Action>`。
- guard 与 action 分离，是因为它们语义不同：guard 决定能不能转，action 决定转完做什么。

## 7. 常见错误（自查）

- fire 里先执行 action 再校验 guard，非法操作也触发了退款。
- CSV 解析用 `split(",")` 但空字段被吞掉（`split(",", -1)` 才能保留尾部空串）。

## 8. 加分项

- 给 `StateMachine` 加 `List<String> path(String from, String event)` 预演转换链。

## 9. 提交与评审

完成后把 `src` 目录（或整个题目文件夹）发给我，我会按下面 5 个维度评分并给出改进建议：

| 维度 | 权重 | 关注点 |
| --- | --- | --- |
| 模式落地准确性 | 30 | 角色是否齐备、职责是否与 GoF 意图一致、有没有"为了用而用" |
| 职责划分 | 20 | 类间耦合、单一职责、依赖倒置 |
| 扩展性 | 20 | 新增一种实现/规则时是否需要改动已有代码（开闭原则） |
| 边界与健壮性 | 15 | 空值、并发、异常、非法输入 |
| 代码风格 | 15 | 命名、常量、Javadoc、日志 |
