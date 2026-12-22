# 22-2 单据审核流程模板

| 项目 | 内容 |
| --- | --- |
| 题号 | 22-2 |
| 设计模式 | 模板方法模式（Template Method） |
| 难度 | 进阶 |
| 建议用时 | 55 分钟 |
| 运行环境 | JDK 8，无数据库、无第三方依赖 |

## 1. 业务背景

销售订单、采购订单、付款单的审核流程都是'校验 → 计算 → 审批 → 记账 → 通知'，细节不同、顺序不能乱。现在三套流程各写一遍，运维排查时连日志格式都不一样。

## 2. 功能需求

1. `AbstractAuditFlow`：`public final AuditResult audit(Document doc)`，五步固定；抽象 `preCheck/calculate/postAccounting`；钩子 `beforeAudit/afterAudit/needNotify()`。
2. 三个子类：`SalesOrderAuditFlow`、`PurchaseOrderAuditFlow`、`PaymentAuditFlow`。
3. `AuditResult`：成功标志、失败步骤、消息、耗时、审批流水号。
4. 模板方法里每步都要打日志（`[步骤名] 开始/成功/失败`），任何一步抛异常立即终止并返回失败（不抛出）。
5. `Demo`：三种单据各跑一次，其中采购订单在'计算'步骤失败（数量为 0）。

## 3. 代码骨架

方法体全部是 `TODO`，需要你自己补全；类名、方法签名可以按需增删，但请不要把模式角色写丢。

| 类型 | 形态 | 职责 |
| --- | --- | --- |
| `Document` | 类 | 单据 |
| `AuditResult` | 类 | 审核结果 |
| `AbstractAuditFlow` | 抽象类 | 审核流程模板 |
| `SalesOrderAuditFlow` | 类 | 销售订单审核 |
| `PurchaseOrderAuditFlow` | 类 | 采购订单审核 |
| `PaymentAuditFlow` | 类 | 付款单审核 |
| `Demo` | 类 | 本题的演示入口，验收清单里的场景都在这里跑出来 |

目录结构：

```
02-document-review-process-template/
├── README.md
├── run.sh
└── src/main/java/erp/template/p2/
    ├── AbstractAuditFlow.java
    ├── AuditResult.java
    ├── Demo.java
    ├── Document.java
    ├── PaymentAuditFlow.java
    ├── PurchaseOrderAuditFlow.java
    └── SalesOrderAuditFlow.java
```

## 4. 数据与运行

本题不依赖外部文件，样例数据直接写死在 Java 源码里（见 `Demo` 或常量类）。

```bash
# 先进入本题目录（就是 README 所在的这一层）
./run.sh
```

运行后按 `Demo` 里打印的顺序核对结果；建议在 `Demo` 里至少覆盖正常流程 + 1 个异常分支。

## 5. 验收清单

- [ ] 三种单据都产出审批流水号
- [ ] 采购订单数量为 0 时失败，`failedStep` 为'计算'
- [ ] 每步都打印了 `[步骤] 开始/成功` 日志，格式统一
- [ ] `audit` 是 final，子类无法改变五步顺序
- [ ] `beforeAudit` 钩子在子类不覆盖时不影响流程

## 6. 设计提示

- 模板方法的价值是'流程与日志格式统一'，运维排查成本会明显下降。
- 把每步包在 `step(name, () -> ...)` 里，异常处理只写一次。

## 7. 常见错误（自查）

- 每个子类自己写 try-catch，日志格式又散了。
- 把 `audit` 写成 protected，子类随手覆盖。

## 8. 加分项

- 支持'驳回后重新审核'：加 `reAudit` 并复用同一骨架。

## 9. 提交与评审

完成后把 `src` 目录（或整个题目文件夹）发给我，我会按下面 5 个维度评分并给出改进建议：

| 维度 | 权重 | 关注点 |
| --- | --- | --- |
| 模式落地准确性 | 30 | 角色是否齐备、职责是否与 GoF 意图一致、有没有"为了用而用" |
| 职责划分 | 20 | 类间耦合、单一职责、依赖倒置 |
| 扩展性 | 20 | 新增一种实现/规则时是否需要改动已有代码（开闭原则） |
| 边界与健壮性 | 15 | 空值、并发、异常、非法输入 |
| 代码风格 | 15 | 命名、常量、Javadoc、日志 |
