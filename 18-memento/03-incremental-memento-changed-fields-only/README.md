# 18-3 增量备忘录（只存变更字段）

| 项目 | 内容 |
| --- | --- |
| 题号 | 18-3 |
| 设计模式 | 备忘录模式（Memento） |
| 难度 | 综合 |
| 建议用时 | 70 分钟 |
| 运行环境 | JDK 8，无数据库、无第三方依赖 |

## 1. 业务背景

单据有 30 个字段，每次编辑存全量快照，20 步 × 30 字段 × 上万在线用户，内存直接撑爆。要求只存变更字段（增量），恢复时按顺序重放。

## 2. 功能需求

1. `FieldChange`：field、oldValue、newValue。
2. `IncrementalMemento`：`List<FieldChange>` + 操作人 + 时间戳；同一字段多次修改要合并（只留首次 oldValue 与末次 newValue）。
3. `Document`（Originator）：`set(field, value)` 记录变更（未 commit 的变更进 pending），`commit()` 生成一次快照，`apply(m)` 正向应用，`revert(m)` 反向应用。
4. `History.restore(step)`：从当前状态反推/正推到目标步骤；说明你选的是'从初始重放'还是'从当前回退'，以及为什么。
5. `Demo`：改 5 个字段（其中一个字段改两次），验证快照里变更条数少于 5，恢复正确。

## 3. 代码骨架

方法体全部是 `TODO`，需要你自己补全；类名、方法签名可以按需增删，但请不要把模式角色写丢。

| 类型 | 形态 | 职责 |
| --- | --- | --- |
| `FieldChange` | 类 | 字段变更 |
| `IncrementalMemento` | 类 | 增量快照 |
| `Document` | 类 | 单据（Originator） |
| `History` | 类 | 增量历史 |
| `Demo` | 类 | 本题的演示入口，验收清单里的场景都在这里跑出来 |

目录结构：

```
03-incremental-memento-changed-fields-only/
├── README.md
├── run.sh
└── src/main/java/erp/memento/p3/
    ├── Demo.java
    ├── Document.java
    ├── FieldChange.java
    ├── History.java
    └── IncrementalMemento.java
```

## 4. 数据与运行

本题不依赖外部文件，样例数据直接写死在 Java 源码里（见 `Demo` 或常量类）。

```bash
# 先进入本题目录（就是 README 所在的这一层）
./run.sh
```

运行后按 `Demo` 里打印的顺序核对结果；建议在 `Demo` 里至少覆盖正常流程 + 1 个异常分支。

## 5. 验收清单

- [ ] 改了 5 次（A 字段改两次）后一次提交，快照里变更 4 条而不是 5 条
- [ ] `restore(doc, 0)` 回到初始状态
- [ ] `revert` 时同一字段的多次变更按倒序回退，结果正确
- [ ] `fields` 的 key 顺序稳定（`LinkedHashMap`）
- [ ] 快照对象不可修改（`getChanges()` 返回只读视图）

## 6. 设计提示

- 合并规则：同一字段在一个事务内多次修改，只保留第一次的 oldValue 和最后一次的 newValue。
- revert 必须**倒序**遍历 changes，否则同字段多次改会恢复成中间值。

## 7. 常见错误（自查）

- 合并时不更新 newValue，恢复后是中间值。
- `apply` 里按 Map 遍历而不是 List 顺序，字段间有依赖时出错。

## 8. 加分项

- 支持'全量锚点 + 增量'：每 10 步存一次全量，恢复更快。

## 9. 提交与评审

完成后把 `src` 目录（或整个题目文件夹）发给我，我会按下面 5 个维度评分并给出改进建议：

| 维度 | 权重 | 关注点 |
| --- | --- | --- |
| 模式落地准确性 | 30 | 角色是否齐备、职责是否与 GoF 意图一致、有没有"为了用而用" |
| 职责划分 | 20 | 类间耦合、单一职责、依赖倒置 |
| 扩展性 | 20 | 新增一种实现/规则时是否需要改动已有代码（开闭原则） |
| 边界与健壮性 | 15 | 空值、并发、异常、非法输入 |
| 代码风格 | 15 | 命名、常量、Javadoc、日志 |
