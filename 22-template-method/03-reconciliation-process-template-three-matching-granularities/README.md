# 22-3 对账流程模板（三种匹配粒度）

| 项目 | 内容 |
| --- | --- |
| 题号 | 22-3 |
| 设计模式 | 模板方法模式（Template Method） |
| 难度 | 综合 |
| 建议用时 | 65 分钟 |
| 运行环境 | JDK 8，无数据库、无第三方依赖 |

## 1. 业务背景

对账流程：加载 → 匹配 → 差异分析 → 生成差异单 → 通知。不同供应商对账粒度不同（按单号/按物料/按日期），有些供应商不需要生成差异单只要邮件。流程一样、细节不同，还有'无论成功失败都要写审计日志'的硬要求。

## 2. 功能需求

1. `AbstractReconciler`：`public final ReconciliationReport run(String supplier, YearMonth period)`，五步固定。
2. 抽象方法：`load(...)`、`match(...)`、`analyze(...)`；钩子：`generateDiffFile()`、`needNotify()`、`onDiffFound(...)`。
3. 三个子类：`ByPoNoReconciler`、`ByItemReconciler`、`ByDateReconciler`，只实现 `match` 差异（`load`/`analyze` 可给默认实现）。
4. 模板里用 `finally` 保证审计日志一定被写（`out/recon-<supplier>-<period>.log`），即使 `match` 抛异常。
5. `Demo`：三个子类跑同一份数据（`data/purchase.csv`、`data/invoice.csv` 可复用第 10 组的格式），打印各自差异条数。

## 3. 代码骨架

方法体全部是 `TODO`，需要你自己补全；类名、方法签名可以按需增删，但请不要把模式角色写丢。

| 类型 | 形态 | 职责 |
| --- | --- | --- |
| `ReconciliationReport` | 类 | 对账报告 |
| `AbstractReconciler` | 抽象类 | 对账模板 |
| `ByPoNoReconciler` | 类 | 按单号对账 |
| `ByItemReconciler` | 类 | 按物料对账 |
| `ByDateReconciler` | 类 | 按日期对账 |
| `Demo` | 类 | 本题的演示入口，验收清单里的场景都在这里跑出来 |

目录结构：

```
03-reconciliation-process-template-three-matching-granularities/
├── README.md
├── run.sh
└── src/main/java/erp/template/p3/
    ├── AbstractReconciler.java
    ├── ByDateReconciler.java
    ├── ByItemReconciler.java
    ├── ByPoNoReconciler.java
    ├── Demo.java
    └── ReconciliationReport.java
```

## 4. 数据与运行

本题不依赖外部文件，样例数据直接写死在 Java 源码里（见 `Demo` 或常量类）。

```bash
# 先进入本题目录（就是 README 所在的这一层）
./run.sh
```

运行后按 `Demo` 里打印的顺序核对结果；建议在 `Demo` 里至少覆盖正常流程 + 1 个异常分支。

## 5. 验收清单

- [ ] 三种粒度得出的差异条数不同（Demo 打印对比）
- [ ] `ByItemReconciler` 不生成差异单文件（`fileGenerated` 为 false）
- [ ] `match` 抛异常时 `out/recon-*.log` 仍然被写入（finally 生效）
- [ ] `run` 是 final，子类改不了五步顺序
- [ ] 报告对象里能看到是否生成文件、是否通知

## 6. 设计提示

- 钩子方法给了'可选步骤'，这是模板方法比'抽象方法全强制'更灵活的地方。
- finally 里写日志要注意：不能让 finally 抛异常覆盖原始异常。

## 7. 常见错误（自查）

- 把审计日志写在 try 里，异常一抛就丢了。
- 钩子返回 boolean 但模板里忘了判断，配置形同虚设。

## 8. 加分项

- 加一个 `ReconcilerRegistry`，按供应商编码自动选择子类。

## 9. 提交与评审

完成后把 `src` 目录（或整个题目文件夹）发给我，我会按下面 5 个维度评分并给出改进建议：

| 维度 | 权重 | 关注点 |
| --- | --- | --- |
| 模式落地准确性 | 30 | 角色是否齐备、职责是否与 GoF 意图一致、有没有"为了用而用" |
| 职责划分 | 20 | 类间耦合、单一职责、依赖倒置 |
| 扩展性 | 20 | 新增一种实现/规则时是否需要改动已有代码（开闭原则） |
| 边界与健壮性 | 15 | 空值、并发、异常、非法输入 |
| 代码风格 | 15 | 命名、常量、Javadoc、日志 |
