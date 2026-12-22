# 02-3 入库单解析器工厂（按格式自动识别）

| 项目 | 内容 |
| --- | --- |
| 题号 | 02-3 |
| 设计模式 | 工厂方法模式（Factory Method） |
| 难度 | 综合 |
| 建议用时 | 60 分钟 |
| 运行环境 | JDK 8，无数据库、无第三方依赖 |

## 1. 业务背景

供应商发来的入库通知有 CSV 和 XML 两种格式，下半年还会有 JSON 和 EDI。系统要自动识别格式并解析成统一的 `InboundDoc`，解析失败要能定位到具体行号，否则仓库只能拿着文件找 IT 猜。

## 2. 功能需求

1. `InboundParser` 接口：`String name()`、`boolean supports(String firstLine)`、`InboundDoc parse(Path file) throws IOException`。
2. `InboundDoc`（单据号、供应商、日期、`List<InboundLine>`）与 `InboundLine`（物料、数量、批次）两个数据结构。
3. `CsvInboundParser`（首行 `docNo,supplier,item,qty,batch`）、`XmlInboundParser`（首行以 `<?xml` 开头）两个实现。
4. `InboundParserFactory` 内部持有 `List<InboundParser>`，按注册顺序取第一个 `supports` 为真的；无匹配抛自定义 `UnsupportedDocumentException`（继承 `RuntimeException`，消息里带文件名）。
5. 解析后统一校验：数量必须 > 0、批次为空填 `NA`，校验失败抛带行号的 `IllegalArgumentException`（如 `第 3 行: 数量必须大于 0`）。
6. 新增 JSON 格式时不改工厂，只加一个实现 + 注册。

## 3. 代码骨架

方法体全部是 `TODO`，需要你自己补全；类名、方法签名可以按需增删，但请不要把模式角色写丢。

| 类型 | 形态 | 职责 |
| --- | --- | --- |
| `InboundLine` | 类 | 入库明细行 |
| `InboundDoc` | 类 | 解析后的统一入库单 |
| `InboundParser` | 接口 | 入库单解析器 |
| `CsvInboundParser` | 类 | CSV 解析器 |
| `InboundParserFactory` | 类 | 解析器工厂（按 supports 自识别） |
| `Demo` | 类 | 本题的演示入口，验收清单里的场景都在这里跑出来 |

目录结构：

```
03-inbound-order-parser-factory-auto-format-detection/
├── README.md
├── data/
│   ├── inbound.csv
│   └── inbound.xml
├── run.sh
└── src/main/java/erp/factorymethod/p3/
    ├── CsvInboundParser.java
    ├── Demo.java
    ├── InboundDoc.java
    ├── InboundLine.java
    ├── InboundParser.java
    └── InboundParserFactory.java
```

## 4. 数据与运行

本题数据放在 `data/` 下，用文件读写实现（不涉及数据库）：

- `data/inbound.csv`：题目自带样例数据，读取时用相对路径即可（`run.sh` 已 `cd` 到题目目录）。
- `data/inbound.xml`：题目自带样例数据，读取时用相对路径即可（`run.sh` 已 `cd` 到题目目录）。

```bash
# 先进入本题目录（就是 README 所在的这一层）
./run.sh
```

运行后按 `Demo` 里打印的顺序核对结果；建议在 `Demo` 里至少覆盖正常流程 + 1 个异常分支。

## 5. 验收清单

- [ ] `data/inbound.csv` 能被识别并解析，空批次自动填 NA
- [ ] `data/inbound.xml` 首行即被识别为 XML（XML 解析器由你补）
- [ ] `inbound.csv` 里数量为 -5 的那行报错信息包含 `第 4 行`
- [ ] 把 `.csv` 改名为 `.txt` 仍能识别（识别靠内容不靠后缀），并加一个 `.bin` 文件测试异常分支
- [ ] `parserNames()` 输出与注册顺序一致

## 6. 设计提示

- 识别靠首行内容而不是文件后缀，因为供应商邮件附件经常乱起名。
- XML 用 JDK 自带的 `javax.xml.parsers.DocumentBuilderFactory` 就够了，不要引第三方库。
- 行号从 1 开始且包含表头行，报错时和 Excel 行号对得上，仓库才看得懂。

## 7. 常见错误（自查）

- `Files.readAllLines` 读大文件 OOM（本题文件小可以，但注释里要说明）。
- CSV 用 `split(",")` 后不校验列数，少一列就 ArrayIndexOutOfBounds。
- 工厂里写死 `if (firstLine.startsWith("docNo"))`，第三题的扩展要求就过不了。

## 8. 加分项

- 支持 `qty` 带千分位（`1,200`）的脏数据。
- 解析完打印'单据号 / 行数 / 总数量'的汇总摘要。

## 9. 提交与评审

完成后把 `src` 目录（或整个题目文件夹）发给我，我会按下面 5 个维度评分并给出改进建议：

| 维度 | 权重 | 关注点 |
| --- | --- | --- |
| 模式落地准确性 | 30 | 角色是否齐备、职责是否与 GoF 意图一致、有没有"为了用而用" |
| 职责划分 | 20 | 类间耦合、单一职责、依赖倒置 |
| 扩展性 | 20 | 新增一种实现/规则时是否需要改动已有代码（开闭原则） |
| 边界与健壮性 | 15 | 空值、并发、异常、非法输入 |
| 代码风格 | 15 | 命名、常量、Javadoc、日志 |
