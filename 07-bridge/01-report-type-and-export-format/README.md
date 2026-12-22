# 07-1 报表类型 × 导出格式

| 项目 | 内容 |
| --- | --- |
| 题号 | 07-1 |
| 设计模式 | 桥接模式（Bridge） |
| 难度 | 基础 |
| 建议用时 | 35 分钟 |
| 运行环境 | JDK 8，无数据库、无第三方依赖 |

## 1. 业务背景

报表有两个独立变化的维度：业务维度（销售月报、库存周转报、应收账龄表）和输出维度（Excel、PDF、CSV）。如果用继承，3×3 就是 9 个子类，明年加一种格式还要再加 3 个。

## 2. 功能需求

1. 实现化接口 `ReportRenderer`：`String render(String title, List<String[]> rows)`、`String format()`。
2. 抽象化 `Report`：持有 `ReportRenderer`，`String output()` 固定流程（取标题 → 取数据 → 交给 renderer），子类只实现 `title()` 与 `loadData()`。
3. 三个报表子类：`SalesMonthlyReport`、`InventoryTurnoverReport`、`ArrearsAgingReport`；两个 renderer：`CsvRenderer`（给骨架）、`PdfRenderer`（你写）。
4. 支持运行期换 renderer：`report.setRenderer(new PdfRenderer())` 后 `output()` 立即变格式。
5. `Demo` 打印 '3 种报表 × 2 种格式' 的 6 种组合，并说明新增格式只需加 1 个类。

## 3. 代码骨架

方法体全部是 `TODO`，需要你自己补全；类名、方法签名可以按需增删，但请不要把模式角色写丢。

| 类型 | 形态 | 职责 |
| --- | --- | --- |
| `ReportRenderer` | 接口 | 输出格式实现化接口 |
| `CsvRenderer` | 类 | CSV 渲染器 |
| `Report` | 抽象类 | 报表抽象（持有 renderer） |
| `SalesMonthlyReport` | 类 | 销售月报 |
| `InventoryTurnoverReport` | 类 | 库存周转报 |
| `Demo` | 类 | 本题的演示入口，验收清单里的场景都在这里跑出来 |

目录结构：

```
01-report-type-and-export-format/
├── README.md
├── run.sh
└── src/main/java/erp/bridge/p1/
    ├── CsvRenderer.java
    ├── Demo.java
    ├── InventoryTurnoverReport.java
    ├── Report.java
    ├── ReportRenderer.java
    └── SalesMonthlyReport.java
```

## 4. 数据与运行

本题不依赖外部文件，样例数据直接写死在 Java 源码里（见 `Demo` 或常量类）。

```bash
# 先进入本题目录（就是 README 所在的这一层）
./run.sh
```

运行后按 `Demo` 里打印的顺序核对结果；建议在 `Demo` 里至少覆盖正常流程 + 1 个异常分支。

## 5. 验收清单

- [ ] `new SalesMonthlyReport(new CsvRenderer()).output()` 与换成 PdfRenderer 后输出不同
- [ ] `Report` 里没有 `if (format == ...)`，也没有引用具体 renderer 类
- [ ] 新增 `ExcelRenderer` 只加一个类，`Report` 与三个报表零改动
- [ ] 三个报表类各自只有 title/loadData 两个方法，没有重复的输出逻辑

## 6. 设计提示

- 桥接的关键词是'组合两个维度'：`Report` 组合 `ReportRenderer`，而不是继承它。
- `output()` 是 `final` 吗？建议是——流程不该被子类改。

## 7. 常见错误（自查）

- 把 `Report` 写成接口 + 9 个实现类，那就退化成继承了。
- `report.setRenderer(null)` 没做校验，运行期 NPE。

## 8. 加分项

- 加 `ReportRenderer` 的第三个实现 `HtmlRenderer`，统计新增代码行数。

## 9. 提交与评审

完成后把 `src` 目录（或整个题目文件夹）发给我，我会按下面 5 个维度评分并给出改进建议：

| 维度 | 权重 | 关注点 |
| --- | --- | --- |
| 模式落地准确性 | 30 | 角色是否齐备、职责是否与 GoF 意图一致、有没有"为了用而用" |
| 职责划分 | 20 | 类间耦合、单一职责、依赖倒置 |
| 扩展性 | 20 | 新增一种实现/规则时是否需要改动已有代码（开闭原则） |
| 边界与健壮性 | 15 | 空值、并发、异常、非法输入 |
| 代码风格 | 15 | 命名、常量、Javadoc、日志 |
