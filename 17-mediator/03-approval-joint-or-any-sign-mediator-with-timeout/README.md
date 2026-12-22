# 17-3 审批会签/或签中介者（含超时）

| 项目 | 内容 |
| --- | --- |
| 题号 | 17-3 |
| 设计模式 | 中介者模式（Mediator） |
| 难度 | 综合 |
| 建议用时 | 65 分钟 |
| 运行环境 | JDK 8，无数据库、无第三方依赖 |

## 1. 业务背景

一张单据要经过多个审批人：会签（全部通过才通过）、或签（一人通过即可）、串签（按顺序）。审批人之间不需要知道彼此，只和'审批流'打交道；超过 24 小时没决策要自动视为拒绝并通知所有人。

## 2. 功能需求

1. `ApprovalMediator` 接口：`void receive(Participant p, boolean approve, String comment)`、`String state()`、`List<String> trail()`。
2. `Participant`：id、name、decision 状态（未决/通过/拒绝/超时），`request(ApprovalMediator)` 加入审批，`decide(...)` 提交决策。
3. `CountersignMediator`（会签）：所有人都通过才 APPROVED，任一拒绝立即 REJECTED。
4. `AnySignMediator`（或签）：任一通过立即 APPROVED；全部拒绝才 REJECTED。
5. 超时：`void timeout(long nowMillis)`，超过 `deadline` 仍未决策的参与者标记 TIMEOUT 并按拒绝处理。
6. `Demo`：会签 3 人（1 拒）、或签 3 人（1 通）、超时三种场景。

## 3. 代码骨架

方法体全部是 `TODO`，需要你自己补全；类名、方法签名可以按需增删，但请不要把模式角色写丢。

| 类型 | 形态 | 职责 |
| --- | --- | --- |
| `Decision` | 类（final） | 决策状态常量 |
| `Participant` | 类 | 审批参与者 |
| `ApprovalMediator` | 接口 | 审批中介者 |
| `AbstractApprovalMediator` | 抽象类 | 中介者基类（公共的登记与轨迹） |
| `CountersignMediator` | 类 | 会签（全通过才通过） |
| `AnySignMediator` | 类 | 或签（一人通过即可） |
| `Demo` | 类 | 本题的演示入口，验收清单里的场景都在这里跑出来 |

目录结构：

```
03-approval-joint-or-any-sign-mediator-with-timeout/
├── README.md
├── run.sh
└── src/main/java/erp/mediator/p3/
    ├── AbstractApprovalMediator.java
    ├── AnySignMediator.java
    ├── ApprovalMediator.java
    ├── CountersignMediator.java
    ├── Decision.java
    ├── Demo.java
    └── Participant.java
```

## 4. 数据与运行

本题不依赖外部文件，样例数据直接写死在 Java 源码里（见 `Demo` 或常量类）。

```bash
# 先进入本题目录（就是 README 所在的这一层）
./run.sh
```

运行后按 `Demo` 里打印的顺序核对结果；建议在 `Demo` 里至少覆盖正常流程 + 1 个异常分支。

## 5. 验收清单

- [ ] 会签：1 人拒绝后 state 立即变 REJECTED，且后续决策不再改变结果
- [ ] 或签：1 人通过即 APPROVED
- [ ] 超时后未决者标记 TIMEOUT，会签结果变 REJECTED
- [ ] `trail()` 能还原审批过程（谁在什么时候做了什么）
- [ ] 参与者之间没有直接引用

## 6. 设计提示

- 会签/或签的差异只有'判定条件'，公共部分（登记、轨迹、超时）放基类，这就是模板方法 + 中介者的组合。
- 判定完成后要'冻结'，否则后续决策会把结果改回来。

## 7. 常见错误（自查）

- `receive` 里不判断 state，已通过的审批被后来的拒绝改掉。
- 超时用 `System.currentTimeMillis()` 直接读，Demo 无法模拟时间（应该传参）。

## 8. 加分项

- 加 `SequentialMediator`（串签：必须按顺序决策，跳人抛异常）。

## 9. 提交与评审

完成后把 `src` 目录（或整个题目文件夹）发给我，我会按下面 5 个维度评分并给出改进建议：

| 维度 | 权重 | 关注点 |
| --- | --- | --- |
| 模式落地准确性 | 30 | 角色是否齐备、职责是否与 GoF 意图一致、有没有"为了用而用" |
| 职责划分 | 20 | 类间耦合、单一职责、依赖倒置 |
| 扩展性 | 20 | 新增一种实现/规则时是否需要改动已有代码（开闭原则） |
| 边界与健壮性 | 15 | 空值、并发、异常、非法输入 |
| 代码风格 | 15 | 命名、常量、Javadoc、日志 |
