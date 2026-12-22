# 20-2 采购申请审批状态与可编辑字段

| 项目 | 内容 |
| --- | --- |
| 题号 | 20-2 |
| 设计模式 | 状态模式（State） |
| 难度 | 进阶 |
| 建议用时 | 55 分钟 |
| 运行环境 | JDK 8，无数据库、无第三方依赖 |

## 1. 业务背景

采购申请：草稿 → 提交 → 审批中 → 通过/驳回 → 关闭。驳回后能改再提交，通过后不能改。每个状态可执行的操作与可编辑字段都不同，现在到处判断状态字符串。

## 2. 功能需求

1. `PrApplyState` 接口：`submit/approve/reject/close`、`edit(PurchaseApply, field, value)`、`String name()`、`Set<String> editableFields()`。
2. 五个状态类：`DraftState`、`SubmittedState`、`ApprovedState`、`RejectedState`、`ClosedState`。
3. `PurchaseApply`（Context）：字段 Map，`history` 记录每次状态变化（时间 + 旧 → 新 + 操作人）。
4. 编辑约束：只有 Draft/Rejected 能编辑，且只能编辑 `editableFields()` 里的字段；编辑已提交的单据抛 `IllegalStateException`。
5. `Demo`：走'草稿→提交→驳回→改金额→再提交→通过'，再尝试在已通过状态下改价格（应被拒）。

## 3. 代码骨架

方法体全部是 `TODO`，需要你自己补全；类名、方法签名可以按需增删，但请不要把模式角色写丢。

| 类型 | 形态 | 职责 |
| --- | --- | --- |
| `PrApplyState` | 接口 | 采购申请状态 |
| `DraftState` | 类 | 草稿 |
| `SubmittedState` | 类 | 审批中 |
| `ApprovedState` | 类 | 已通过 |
| `RejectedState` | 类 | 已驳回 |
| `ClosedState` | 类 | 已关闭 |
| `PurchaseApply` | 类 | 采购申请（Context） |
| `Demo` | 类 | 本题的演示入口，验收清单里的场景都在这里跑出来 |

目录结构：

```
02-purchase-request-approval-state-and-editable-fields/
├── README.md
├── run.sh
└── src/main/java/erp/state/p2/
    ├── ApprovedState.java
    ├── ClosedState.java
    ├── Demo.java
    ├── DraftState.java
    ├── PrApplyState.java
    ├── PurchaseApply.java
    ├── RejectedState.java
    └── SubmittedState.java
```

## 4. 数据与运行

本题不依赖外部文件，样例数据直接写死在 Java 源码里（见 `Demo` 或常量类）。

```bash
# 先进入本题目录（就是 README 所在的这一层）
./run.sh
```

运行后按 `Demo` 里打印的顺序核对结果；建议在 `Demo` 里至少覆盖正常流程 + 1 个异常分支。

## 5. 验收清单

- [ ] 草稿能改金额，提交后改金额抛异常
- [ ] 驳回后能改金额并重新提交
- [ ] 通过后改价格被拒，消息含当前状态
- [ ] `history()` 完整记录四次状态变化
- [ ] 状态类里没有直接改 `fields`（都通过 `apply.get/setField`）

## 6. 设计提示

- '能编辑哪些字段'放在状态里，而不是在 Service 里堆 if，这是状态模式最大的收益。
- 历史记录放在 Context 的 `setState` 里统一记，状态类只负责判断能不能转。

## 7. 常见错误（自查）

- 状态类里直接 `apply.fields.put(...)`，绕过了字段白名单校验。
- 驳回后重新提交没有清空驳回原因，历史看起来像没驳回过。

## 8. 加分项

- 加 `withdraw`（撤回）：审批中可撤回回到草稿。

## 9. 提交与评审

完成后把 `src` 目录（或整个题目文件夹）发给我，我会按下面 5 个维度评分并给出改进建议：

| 维度 | 权重 | 关注点 |
| --- | --- | --- |
| 模式落地准确性 | 30 | 角色是否齐备、职责是否与 GoF 意图一致、有没有"为了用而用" |
| 职责划分 | 20 | 类间耦合、单一职责、依赖倒置 |
| 扩展性 | 20 | 新增一种实现/规则时是否需要改动已有代码（开闭原则） |
| 边界与健壮性 | 15 | 空值、并发、异常、非法输入 |
| 代码风格 | 15 | 命名、常量、Javadoc、日志 |
