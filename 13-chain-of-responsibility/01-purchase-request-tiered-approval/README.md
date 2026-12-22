# 13-1 采购申请分级审批

| 项目 | 内容 |
| --- | --- |
| 题号 | 13-1 |
| 设计模式 | 责任链模式（Chain of Responsibility） |
| 难度 | 基础 |
| 建议用时 | 30 分钟 |
| 运行环境 | JDK 8，无数据库、无第三方依赖 |

## 1. 业务背景

采购申请审批：≤5000 主管审；≤50000 经理审；≤200000 总监审；再往上要副总。现在代码里 if-else 嵌了四层，加一级要改整段，而且审批路径查不到。

## 2. 功能需求

1. `Approver` 抽象：`Approver setNext(Approver)`、`ApprovalResult approve(PurchaseRequest req)`、`String role()`、`BigDecimal limit()`。
2. `AbstractApprover`：`approve` 里先判断 `req.amount <= limit()`，能处理就通过；不能处理且有 next 就转发；没有 next 返回'无人可审'。
3. 三个具体审批人：`SupervisorApprover`(5000)、`ManagerApprover`(50000)、`DirectorApprover`(200000)。
4. `ApprovalResult`：`approved`、`approver`、`path`（经过的审批人列表）、`message`。
5. `Demo`：500 / 8000 / 80000 / 500000 四笔，打印审批路径。

## 3. 代码骨架

方法体全部是 `TODO`，需要你自己补全；类名、方法签名可以按需增删，但请不要把模式角色写丢。

| 类型 | 形态 | 职责 |
| --- | --- | --- |
| `PurchaseRequest` | 类 | 采购申请 |
| `ApprovalResult` | 类 | 审批结果 |
| `Approver` | 抽象类 | 审批人（链节点） |
| `SupervisorApprover` | 类 | 主管（5000 以内） |
| `ManagerApprover` | 类 | 经理（5 万以内） |
| `DirectorApprover` | 类 | 总监（20 万以内） |
| `Demo` | 类 | 本题的演示入口，验收清单里的场景都在这里跑出来 |

目录结构：

```
01-purchase-request-tiered-approval/
├── README.md
├── run.sh
└── src/main/java/erp/chain/p1/
    ├── ApprovalResult.java
    ├── Approver.java
    ├── Demo.java
    ├── DirectorApprover.java
    ├── ManagerApprover.java
    ├── PurchaseRequest.java
    └── SupervisorApprover.java
```

## 4. 数据与运行

本题不依赖外部文件，样例数据直接写死在 Java 源码里（见 `Demo` 或常量类）。

```bash
# 先进入本题目录（就是 README 所在的这一层）
./run.sh
```

运行后按 `Demo` 里打印的顺序核对结果；建议在 `Demo` 里至少覆盖正常流程 + 1 个异常分支。

## 5. 验收清单

- [ ] 500 由主管通过，路径只有主管
- [ ] 80000 的路径是 主管→经理→总监（三人都在 path 里）
- [ ] 500000 返回'无人可审'且 approved=false
- [ ] 新增 `VpApprover` 只需 `director.setNext(new VpApprover())`，不改任何已有类
- [ ] 金额为 0 或负数在构造 `PurchaseRequest` 时被拒绝

## 6. 设计提示

- `setNext` 返回 `Approver` 而不是 void，可以写成 `a.setNext(b).setNext(c)`。
- path 记录要在每层转发前 `add(role)`，否则只剩最后一环。

## 7. 常见错误（自查）

- 能处理的节点也继续往下传，结果所有人都审了一遍。
- 链没有封口（最后一个 next 为 null），大额申请直接 NPE。

## 8. 加分项

- 支持'或签'：只要前两级任一通过即可（链上带一个终止标记）。

## 9. 提交与评审

完成后把 `src` 目录（或整个题目文件夹）发给我，我会按下面 5 个维度评分并给出改进建议：

| 维度 | 权重 | 关注点 |
| --- | --- | --- |
| 模式落地准确性 | 30 | 角色是否齐备、职责是否与 GoF 意图一致、有没有"为了用而用" |
| 职责划分 | 20 | 类间耦合、单一职责、依赖倒置 |
| 扩展性 | 20 | 新增一种实现/规则时是否需要改动已有代码（开闭原则） |
| 边界与健壮性 | 15 | 空值、并发、异常、非法输入 |
| 代码风格 | 15 | 命名、常量、Javadoc、日志 |
