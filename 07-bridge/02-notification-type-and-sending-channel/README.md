# 07-2 通知类型 × 发送渠道

| 项目 | 内容 |
| --- | --- |
| 题号 | 07-2 |
| 设计模式 | 桥接模式（Bridge） |
| 难度 | 进阶 |
| 建议用时 | 45 分钟 |
| 运行环境 | JDK 8，无数据库、无第三方依赖 |

## 1. 业务背景

通知有两个变化维度：渠道（邮件、短信、企业微信）和消息内容（审批待办、库存告警、对账差异）。渠道对接细节（SMTP、短信网关、机器人 webhook）和内容排版完全独立变化，现在代码里是 3×3 的 switch 嵌套。

## 2. 功能需求

1. 实现化接口 `MessageSender`：`boolean send(String to, String subject, String body)`、`String channel()`。
2. 抽象化 `Notification`：`void notify(MessageSender sender, String to)`（内部拼装 subject/body）；子类实现 `subject()`、`body()`、`priority()`。
3. 渠道实现：`EmailSender`（正文原样）、`SmsSender`（超过 70 字截断并打印警告）、`WecomSender`（你写）。
4. 通知类型：`ApprovalTodoNotification`（带单号与审批人）、`StockAlertNotification`（带物料与缺口数量）、`ReconDiffNotification`（你写）。
5. `NotificationCenter`：从 `data/notify-rules.csv` 读'通知类型 → 渠道'映射，批量发送并统计成功/失败数。
6. 新增渠道时 `Notification` 及其子类零改动。

## 3. 代码骨架

方法体全部是 `TODO`，需要你自己补全；类名、方法签名可以按需增删，但请不要把模式角色写丢。

| 类型 | 形态 | 职责 |
| --- | --- | --- |
| `MessageSender` | 接口 | 渠道实现化接口 |
| `EmailSender` | 类 | 邮件渠道 |
| `SmsSender` | 类 | 短信渠道 |
| `Notification` | 抽象类 | 通知抽象（内容侧） |
| `ApprovalTodoNotification` | 类 | 审批待办通知 |
| `StockAlertNotification` | 类 | 库存告警通知 |
| `NotificationCenter` | 类 | 通知中心（按规则批量发） |
| `Demo` | 类 | 本题的演示入口，验收清单里的场景都在这里跑出来 |

目录结构：

```
02-notification-type-and-sending-channel/
├── README.md
├── data/
│   └── notify-rules.csv
├── run.sh
└── src/main/java/erp/bridge/p2/
    ├── ApprovalTodoNotification.java
    ├── Demo.java
    ├── EmailSender.java
    ├── MessageSender.java
    ├── Notification.java
    ├── NotificationCenter.java
    ├── SmsSender.java
    └── StockAlertNotification.java
```

## 4. 数据与运行

本题数据放在 `data/` 下，用文件读写实现（不涉及数据库）：

- `data/notify-rules.csv`：题目自带样例数据，读取时用相对路径即可（`run.sh` 已 `cd` 到题目目录）。

```bash
# 先进入本题目录（就是 README 所在的这一层）
./run.sh
```

运行后按 `Demo` 里打印的顺序核对结果；建议在 `Demo` 里至少覆盖正常流程 + 1 个异常分支。

## 5. 验收清单

- [ ] 同一份通知能同时走邮件和短信（规则文件里两行）
- [ ] 短信正文超过 70 字被截断且打印警告
- [ ] `NotificationCenter` 里不需要 `if (type == ...)` 判断渠道
- [ ] 新增 `WecomSender` 后只改注册处，通知类零改动
- [ ] 返回的 `{成功, 失败}` 与规则文件条数一致

## 6. 设计提示

- `Notification` 只管'写什么'，`MessageSender` 只管'怎么发'，两者通过参数组合，而不是通过继承绑定。
- `notify()` 里打印通知类型 + 渠道 + 单号，方便 Demo 核对。

## 7. 常见错误（自查）

- 在 `Notification` 里注入具体的 `EmailSender`，桥接就断了。
- 把优先级排序逻辑塞进 `notify()`，导致每发一条都要排一次序。

## 8. 加分项

- 按 `priority()` 倒序发送，高优先级用短信、低优先级用邮件。

## 9. 提交与评审

完成后把 `src` 目录（或整个题目文件夹）发给我，我会按下面 5 个维度评分并给出改进建议：

| 维度 | 权重 | 关注点 |
| --- | --- | --- |
| 模式落地准确性 | 30 | 角色是否齐备、职责是否与 GoF 意图一致、有没有"为了用而用" |
| 职责划分 | 20 | 类间耦合、单一职责、依赖倒置 |
| 扩展性 | 20 | 新增一种实现/规则时是否需要改动已有代码（开闭原则） |
| 边界与健壮性 | 15 | 空值、并发、异常、非法输入 |
| 代码风格 | 15 | 命名、常量、Javadoc、日志 |
