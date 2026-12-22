# 04-3 月结流水线构建器（Director 配方）

| 项目 | 内容 |
| --- | --- |
| 题号 | 04-3 |
| 设计模式 | 建造者模式（Builder） |
| 难度 | 综合 |
| 建议用时 | 60 分钟 |
| 运行环境 | JDK 8，无数据库、无第三方依赖 |

## 1. 业务背景

月结有 6 个步骤：计提折旧、结转成本、生成凭证、银行对账、出报表、锁账。不同公司用的步骤不一样：小公司只跑'结转成本 + 出报表'，集团要全跑，还有的公司要多插一步'外币重估'。而且顺序不能错——锁账必须在最后。

## 2. 功能需求

1. `MonthEndStep` 接口：`String name()`、`void execute(MonthEndContext ctx)`。
2. `MonthEndContext`：账期（`YearMonth`）、公司代码、`boolean dryRun`、执行日志 `List<String>`、`void log(String msg)`。
3. `MonthEndJob` 不可变（持有 `List<MonthEndStep>`），`run(ctx)` 按顺序执行，记录每步耗时；`dryRun=true` 时只打印不执行。
4. `MonthEndJobBuilder`：`step(MonthEndStep)`、`stepsIf(boolean, MonthEndStep...)`、`skip(String stepName)`、`build()`（build 时校验：不能为空、锁账必须在最后）。
5. `MonthEndDirector`：`standardJob()`（全量）、`liteJob()`（小公司）、`withRevaluation()`（集团 + 外币重估）。
6. `Demo` 跑三套配方，打印每套的步骤顺序与总耗时。

## 3. 代码骨架

方法体全部是 `TODO`，需要你自己补全；类名、方法签名可以按需增删，但请不要把模式角色写丢。

| 类型 | 形态 | 职责 |
| --- | --- | --- |
| `MonthEndContext` | 类 | 月结上下文 |
| `MonthEndStep` | 接口 | 月结步骤 |
| `MonthEndJob` | 类（final） | 月结作业（不可变的步骤序列） |
| `MonthEndJobBuilder` | 类 | 月结作业构建器 |
| `MonthEndDirector` | 类 | 月结配方（Director） |
| `Demo` | 类 | 本题的演示入口，验收清单里的场景都在这里跑出来 |

目录结构：

```
03-month-end-pipeline-builder-director-recipe/
├── README.md
├── run.sh
└── src/main/java/erp/builder/p3/
    ├── Demo.java
    ├── MonthEndContext.java
    ├── MonthEndDirector.java
    ├── MonthEndJob.java
    ├── MonthEndJobBuilder.java
    └── MonthEndStep.java
```

## 4. 数据与运行

本题不依赖外部文件，样例数据直接写死在 Java 源码里（见 `Demo` 或常量类）。

```bash
# 先进入本题目录（就是 README 所在的这一层）
./run.sh
```

运行后按 `Demo` 里打印的顺序核对结果；建议在 `Demo` 里至少覆盖正常流程 + 1 个异常分支。

## 5. 验收清单

- [ ] 三套配方的步骤顺序打印正确，锁账总在最后
- [ ] `skip("银行对账")` 后该步骤不执行
- [ ] `stepsIf(false, ...)` 的步骤不出现
- [ ] `dryRun=true` 时没有任何步骤真正执行（用日志验证）
- [ ] 向 builder 传入 null 步骤被拒绝并提示

## 6. 设计提示

- Director 只负责'配方'，不负责'怎么执行'，这是和模板方法最容易混淆的地方：模板方法是继承定流程，Director 是组合定流程。
- `YearMonth` 是 Java 8 自带的，比 `LocalDate` 更适合表示'账期'。

## 7. 常见错误（自查）

- `build()` 不做顺序校验，第二次插步骤就把锁账挤到中间了。
- `run()` 里直接遍历内部 `List`，外部一改就影响运行。

## 8. 加分项

- 给每步加 `try/catch`，失败时记录'第 N 步失败并终止'，返回失败步骤名。

## 9. 提交与评审

完成后把 `src` 目录（或整个题目文件夹）发给我，我会按下面 5 个维度评分并给出改进建议：

| 维度 | 权重 | 关注点 |
| --- | --- | --- |
| 模式落地准确性 | 30 | 角色是否齐备、职责是否与 GoF 意图一致、有没有"为了用而用" |
| 职责划分 | 20 | 类间耦合、单一职责、依赖倒置 |
| 扩展性 | 20 | 新增一种实现/规则时是否需要改动已有代码（开闭原则） |
| 边界与健壮性 | 15 | 空值、并发、异常、非法输入 |
| 代码风格 | 15 | 命名、常量、Javadoc、日志 |
