# 02-1 报表导出器工厂

| 项目 | 内容 |
| --- | --- |
| 题号 | 02-1 |
| 设计模式 | 工厂方法模式（Factory Method） |
| 难度 | 基础 |
| 建议用时 | 35 分钟 |
| 运行环境 | JDK 8，无数据库、无第三方依赖 |

## 1. 业务背景

月末财务要出'应收账龄表'，同一份数据要导出成 CSV（会计自己对数）和 PDF（给老板签字）。业务代码里现在是 `if (type.equals("pdf")) ... else if ("csv") ...`，每加一种格式就要改主流程，改一次全量测一遍。

## 2. 功能需求

1. `Exporter` 接口：`String format()`、`void export(List<String[]> rows, Path target) throws IOException`。
2. `ExporterFactory` 抽象类：`protected abstract Exporter createExporter()`，并提供 `public final void exportReport(String title, List<String[]> rows, Path target)` 固定流程（打标题 → 拿产品 → 导出 → 打印耗时）。
3. `CsvExporterFactory`、`PdfExporterFactory` 两个具体工厂；CSV 输出 UTF-8 带 BOM（Excel 打开不乱码），PDF 允许写成'伪 PDF'（以 `%PDF-1.4` 开头的文本），重点是流程与多态而不是二进制格式。
4. 新增 Excel 格式时不允许改动 `ExporterFactory` 与已有工厂。
5. `Demo` 读取 `data/receivable.csv` 作为数据源，分别用两个工厂导出到 `out/`。

## 3. 代码骨架

方法体全部是 `TODO`，需要你自己补全；类名、方法签名可以按需增删，但请不要把模式角色写丢。

| 类型 | 形态 | 职责 |
| --- | --- | --- |
| `Exporter` | 接口 | 导出器产品接口 |
| `ExporterFactory` | 抽象类 | 导出器工厂（模板方法固定导出流程） |
| `CsvExporter` | 类 | CSV 导出器（UTF-8 + BOM） |
| `CsvExporterFactory` | 类 | CSV 工厂 |
| `PdfExporterFactory` | 类 | PDF 工厂（产品由你实现） |
| `Demo` | 类 | 本题的演示入口，验收清单里的场景都在这里跑出来 |

目录结构：

```
01-report-exporter-factory/
├── README.md
├── data/
│   └── receivable.csv
├── run.sh
└── src/main/java/erp/factorymethod/p1/
    ├── CsvExporter.java
    ├── CsvExporterFactory.java
    ├── Demo.java
    ├── Exporter.java
    ├── ExporterFactory.java
    └── PdfExporterFactory.java
```

## 4. 数据与运行

本题数据放在 `data/` 下，用文件读写实现（不涉及数据库）：

- `data/receivable.csv`：题目自带样例数据，读取时用相对路径即可（`run.sh` 已 `cd` 到题目目录）。

```bash
# 先进入本题目录（就是 README 所在的这一层）
./run.sh
```

运行后按 `Demo` 里打印的顺序核对结果；建议在 `Demo` 里至少覆盖正常流程 + 1 个异常分支。

## 5. 验收清单

- [ ] `Demo` 用同一个 `exportReport` 方法导出 csv 与 pdf，输出内容不同
- [ ] `out/aging-report.csv` 用 Excel 打开中文不乱码
- [ ] 新增 `ExcelExporterFactory` 时只新增文件，不改 `ExporterFactory` 与 Demo 的调用方式
- [ ] `ExporterFactory` 里没有 `if (format.equals(...))` 这类分支

## 6. 设计提示

- 工厂方法的价值在于'流程在父类、产品在子类'，所以 `exportReport` 一定要 `final`，否则子类会绕过流程。
- `Files.createDirectories(target.getParent())` 先建目录，避免第一次运行就报错。

## 7. 常见错误（自查）

- 把 `createExporter()` 写成 `static`，那就退化成简单工厂了。
- CSV 里用 `String.join` 但不处理字段内的逗号/换行，数据一脏就错列。

## 8. 加分项

- 加一个 `BufferedWriter` 版本，比较直接 `Files.writeString` 在 10 万行时的耗时。

## 9. 提交与评审

完成后把 `src` 目录（或整个题目文件夹）发给我，我会按下面 5 个维度评分并给出改进建议：

| 维度 | 权重 | 关注点 |
| --- | --- | --- |
| 模式落地准确性 | 30 | 角色是否齐备、职责是否与 GoF 意图一致、有没有"为了用而用" |
| 职责划分 | 20 | 类间耦合、单一职责、依赖倒置 |
| 扩展性 | 20 | 新增一种实现/规则时是否需要改动已有代码（开闭原则） |
| 边界与健壮性 | 15 | 空值、并发、异常、非法输入 |
| 代码风格 | 15 | 命名、常量、Javadoc、日志 |
