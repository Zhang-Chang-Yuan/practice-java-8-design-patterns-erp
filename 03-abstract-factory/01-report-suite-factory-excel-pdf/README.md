# 03-1 报表套件工厂（Excel 族 / PDF 族）

| 项目 | 内容 |
| --- | --- |
| 题号 | 03-1 |
| 设计模式 | 抽象工厂模式（Abstract Factory） |
| 难度 | 基础 |
| 建议用时 | 35 分钟 |
| 运行环境 | JDK 8，无数据库、无第三方依赖 |

## 1. 业务背景

报表中心要出'销售月报'，同一份数据既要出 Excel 版（财务自己透视），也要出 PDF 版（发给老板）。两种套件的表格、图表、字体样式实现完全不同，而且不能混用——把 PDF 的图表对象塞进 Excel 单元格，运行期直接崩。

## 2. 功能需求

1. 产品接口：`Table`（`void render(String[][] data)`）、`Chart`（`void draw(String title, int[] series)`）、`Style`（`String font()`、`String border()`）。
2. `ReportSuiteFactory` 接口：`Table createTable()`、`Chart createChart()`、`Style createStyle()`、`String suiteName()`。
3. `ExcelSuiteFactory`、`PdfSuiteFactory` 两族；`ExcelTable`、`ExcelChart` 给骨架，PDF 族三个产品由你实现。
4. `ReportBuilder`（客户端）只依赖抽象工厂与三个产品接口，内部不允许出现 `instanceof ExcelTable` 这类判断，也不允许 `new ExcelTable()`。
5. 加第三族（比如 Word）时 `ReportBuilder` 一行不改，`Demo` 只多一行 `new WordSuiteFactory()`。

## 3. 代码骨架

方法体全部是 `TODO`，需要你自己补全；类名、方法签名可以按需增删，但请不要把模式角色写丢。

| 类型 | 形态 | 职责 |
| --- | --- | --- |
| `Table` | 接口 | 表格产品 |
| `Chart` | 接口 | 图表产品 |
| `Style` | 接口 | 样式产品 |
| `ReportSuiteFactory` | 接口 | 报表套件工厂（一族） |
| `ExcelTable` | 类 | Excel 表格实现 |
| `ExcelChart` | 类 | Excel 图表实现 |
| `ExcelSuiteFactory` | 类 | Excel 套件工厂 |
| `PdfSuiteFactory` | 类 | PDF 套件工厂（三个产品由你实现） |
| `ReportBuilder` | 类 | 报表构建客户端（只依赖抽象） |
| `Demo` | 类 | 本题的演示入口，验收清单里的场景都在这里跑出来 |

目录结构：

```
01-report-suite-factory-excel-pdf/
├── README.md
├── run.sh
└── src/main/java/erp/abstractfactory/p1/
    ├── Chart.java
    ├── Demo.java
    ├── ExcelChart.java
    ├── ExcelSuiteFactory.java
    ├── ExcelTable.java
    ├── PdfSuiteFactory.java
    ├── ReportBuilder.java
    ├── ReportSuiteFactory.java
    ├── Style.java
    └── Table.java
```

## 4. 数据与运行

本题不依赖外部文件，样例数据直接写死在 Java 源码里（见 `Demo` 或常量类）。

```bash
# 先进入本题目录（就是 README 所在的这一层）
./run.sh
```

运行后按 `Demo` 里打印的顺序核对结果；建议在 `Demo` 里至少覆盖正常流程 + 1 个异常分支。

## 5. 验收清单

- [ ] `new ReportBuilder(new ExcelSuiteFactory())` 与 `new ReportBuilder(new PdfSuiteFactory())` 输出风格完全不同但流程一致
- [ ] `ReportBuilder` 里 grep 不到 `new Excel` / `instanceof`
- [ ] 新增 WordSuiteFactory 后 ReportBuilder 零改动
- [ ] 三件套来自同一个工厂（可以在 Demo 里打印它们的类名验证）

## 6. 设计提示

- 抽象工厂的关键是'族'：一个工厂管三个产品的创建，客户端只认识工厂。
- `ReportBuilder` 构造器注入工厂，比在方法参数里传工厂更容易做单测。

## 7. 常见错误（自查）

- 客户端图省事 `new ExcelTable()`，族就散了，第二题会立刻暴露。
- 给工厂加一个'通用'方法（如 `createAnything(String type)`），抽象工厂就退化成简单工厂。

## 8. 加分项

- 加 `WordSuiteFactory` 并在 Demo 里三族对比输出。

## 9. 提交与评审

完成后把 `src` 目录（或整个题目文件夹）发给我，我会按下面 5 个维度评分并给出改进建议：

| 维度 | 权重 | 关注点 |
| --- | --- | --- |
| 模式落地准确性 | 30 | 角色是否齐备、职责是否与 GoF 意图一致、有没有"为了用而用" |
| 职责划分 | 20 | 类间耦合、单一职责、依赖倒置 |
| 扩展性 | 20 | 新增一种实现/规则时是否需要改动已有代码（开闭原则） |
| 边界与健壮性 | 15 | 空值、并发、异常、非法输入 |
| 代码风格 | 15 | 命名、常量、Javadoc、日志 |
