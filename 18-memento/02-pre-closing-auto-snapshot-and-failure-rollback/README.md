# 18-2 月结前自动快照与失败回滚

| 项目 | 内容 |
| --- | --- |
| 题号 | 18-2 |
| 设计模式 | 备忘录模式（Memento） |
| 难度 | 进阶 |
| 建议用时 | 55 分钟 |
| 运行环境 | JDK 8，无数据库、无第三方依赖 |

## 1. 业务背景

月结跑一半失败，账套数据已经被改乱，只能恢复昨天的备份，一天的工作白干。要求跑之前自动快照，失败自动回滚，并且只保留最近 3 次快照（磁盘有限）。

## 2. 功能需求

1. `LedgerMemento`：科目余额 Map 的不可变副本 + 账期 + 版本号 + 创建时间。
2. `Ledger`（Originator）：`post(account, amount)` 改余额、`snapshot(tag)` 生成备忘录、`restore(m)` 恢复。
3. `SnapshotManager`（Caretaker）：`save(tag, m)`，按 tag 索引，最多保留 3 个（超出删最旧）。
4. `MonthEndRunner`：执行前自动快照 → 执行若干步骤 → 失败则 `restore` 并记录；成功也保留快照。
5. `Demo`：中途失败 → 回滚后每个科目余额与快照一致（逐项打印对比）。

## 3. 代码骨架

方法体全部是 `TODO`，需要你自己补全；类名、方法签名可以按需增删，但请不要把模式角色写丢。

| 类型 | 形态 | 职责 |
| --- | --- | --- |
| `LedgerMemento` | 类（final） | 账套快照 |
| `Ledger` | 类 | 账套（Originator） |
| `SnapshotManager` | 类 | 快照管理（Caretaker） |
| `MonthEndRunner` | 类 | 月结执行器 |
| `Demo` | 类 | 本题的演示入口，验收清单里的场景都在这里跑出来 |

目录结构：

```
02-pre-closing-auto-snapshot-and-failure-rollback/
├── README.md
├── run.sh
└── src/main/java/erp/memento/p2/
    ├── Demo.java
    ├── Ledger.java
    ├── LedgerMemento.java
    ├── MonthEndRunner.java
    └── SnapshotManager.java
```

## 4. 数据与运行

本题不依赖外部文件，样例数据直接写死在 Java 源码里（见 `Demo` 或常量类）。

```bash
# 先进入本题目录（就是 README 所在的这一层）
./run.sh
```

运行后按 `Demo` 里打印的顺序核对结果；建议在 `Demo` 里至少覆盖正常流程 + 1 个异常分支。

## 5. 验收清单

- [ ] 失败后所有科目余额与快照完全一致
- [ ] 成功时快照保留，可在 Demo 里打印快照内容
- [ ] 保存 5 次快照后只剩 3 个（`tags()` 长度 3）
- [ ] `LedgerMemento.getBalances()` 改动会抛 UnsupportedOperationException
- [ ] 回滚后 `version` 也回退（验证快照包含版本号）

## 6. 设计提示

- 备忘录要'值拷贝'，否则你保存的是同一个 Map 的引用，回滚等于没回滚。
- Caretaker 只存不读，`SnapshotManager` 不应该解析余额内容。

## 7. 常见错误（自查）

- `snapshot()` 里直接 `this.balances` 传进去，回滚失效。
- 保留 3 个但用 `HashMap` 存，'最旧'无法确定（要用 `LinkedHashMap`）。

## 8. 加分项

- 加 `diff(m1, m2)` 打印两个快照之间的余额差异。

## 9. 提交与评审

完成后把 `src` 目录（或整个题目文件夹）发给我，我会按下面 5 个维度评分并给出改进建议：

| 维度 | 权重 | 关注点 |
| --- | --- | --- |
| 模式落地准确性 | 30 | 角色是否齐备、职责是否与 GoF 意图一致、有没有"为了用而用" |
| 职责划分 | 20 | 类间耦合、单一职责、依赖倒置 |
| 扩展性 | 20 | 新增一种实现/规则时是否需要改动已有代码（开闭原则） |
| 边界与健壮性 | 15 | 空值、并发、异常、非法输入 |
| 代码风格 | 15 | 命名、常量、Javadoc、日志 |
