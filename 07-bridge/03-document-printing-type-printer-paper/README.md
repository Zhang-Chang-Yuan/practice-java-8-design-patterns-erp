# 07-3 单据打印：类型 × 打印机 / 纸张

| 项目 | 内容 |
| --- | --- |
| 题号 | 07-3 |
| 设计模式 | 桥接模式（Bridge） |
| 难度 | 综合 |
| 建议用时 | 60 分钟 |
| 运行环境 | JDK 8，无数据库、无第三方依赖 |

## 1. 业务背景

仓库要打三种单据（拣货单、装箱单、快递面单），可用三种输出（针式打印机、PDF、标签打印机 ZPL）。针式只能打 A4 三联，标签机只能打 100×150 标签，选错组合打出来就是乱码。桥接让组合变自由了，但自由也意味着可能配错。

## 2. 功能需求

1. 实现化接口 `Printer`：`boolean support(String paperType)`、`void print(String content)`、`String name()`。
2. `PaperType` 常量类：`A4_MULTI`（A4 三联）、`A4`、`LABEL_100x150`，私有构造防实例化。
3. 抽象化 `Document`：`String paperType()`、`String buildContent(...)`、`void printTo(Printer p)`——内部先校验 `support`，不支持抛 `UnsupportedOperationException`（消息含单据名与打印机名）。
4. 三个单据类：`PickingList`（拣货单，A4_MULTI）、`PackingListDoc`（装箱单，A4）、`ShippingLabel`（面单，LABEL_100x150）。
5. 三个驱动：`DotMatrixPrinter`（只支持 A4_MULTI）、`PdfPrinter`（支持 A4/A4_MULTI）、`ZplLabelPrinter`（只支持 LABEL）。
6. `Demo` 打印 3×3 组合矩阵，不支持的组合要打印 `[不支持]` 而不是抛出去崩掉。

## 3. 代码骨架

方法体全部是 `TODO`，需要你自己补全；类名、方法签名可以按需增删，但请不要把模式角色写丢。

| 类型 | 形态 | 职责 |
| --- | --- | --- |
| `PaperType` | 类（final） | 纸张类型常量 |
| `Printer` | 接口 | 打印机实现化接口 |
| `Document` | 抽象类 | 单据抽象（持有纸张类型） |
| `PickingList` | 类 | 拣货单（A4 三联） |
| `PackingListDoc` | 类 | 装箱单（A4） |
| `ShippingLabel` | 类 | 快递面单（100×150 标签） |
| `DotMatrixPrinter` | 类 | 针式打印机 |
| `PdfPrinter` | 类 | PDF 输出 |
| `ZplLabelPrinter` | 类 | 标签打印机 |
| `Demo` | 类 | 本题的演示入口，验收清单里的场景都在这里跑出来 |

目录结构：

```
03-document-printing-type-printer-paper/
├── README.md
├── run.sh
└── src/main/java/erp/bridge/p3/
    ├── Demo.java
    ├── Document.java
    ├── DotMatrixPrinter.java
    ├── PackingListDoc.java
    ├── PaperType.java
    ├── PdfPrinter.java
    ├── PickingList.java
    ├── Printer.java
    ├── ShippingLabel.java
    └── ZplLabelPrinter.java
```

## 4. 数据与运行

本题不依赖外部文件，样例数据直接写死在 Java 源码里（见 `Demo` 或常量类）。

```bash
# 先进入本题目录（就是 README 所在的这一层）
./run.sh
```

运行后按 `Demo` 里打印的顺序核对结果；建议在 `Demo` 里至少覆盖正常流程 + 1 个异常分支。

## 5. 验收清单

- [ ] 3×3 矩阵里 5 个合法组合正常打印、4 个非法组合被标记
- [ ] 非法组合抛的异常消息含单据名与打印机名（单独测一次，不要被 Demo 的 try/catch 吞掉）
- [ ] `PaperType` 无法 new（编译不过或运行抛异常）
- [ ] 新增第四种单据（如'退货单，A4'）只加一个类

## 6. 设计提示

- 桥接把'单据'和'打印机'解耦了，但'哪张纸配哪台机器'这类约束必须由抽象层显式校验，否则运行时才发现。
- `printTo` 里先 `support` 再 `print`，这个顺序就是'契约检查'。

## 7. 常见错误（自查）

- `printTo` 里直接 `printer.print()`，把校验责任推给调用方。
- `PaperType` 用 `String` 到处传但从不校验，拼错一个字母要查半天。

## 8. 加分项

- 给 `Printer` 加 `int copies()`，让针式打印机支持三联份数。

## 9. 提交与评审

完成后把 `src` 目录（或整个题目文件夹）发给我，我会按下面 5 个维度评分并给出改进建议：

| 维度 | 权重 | 关注点 |
| --- | --- | --- |
| 模式落地准确性 | 30 | 角色是否齐备、职责是否与 GoF 意图一致、有没有"为了用而用" |
| 职责划分 | 20 | 类间耦合、单一职责、依赖倒置 |
| 扩展性 | 20 | 新增一种实现/规则时是否需要改动已有代码（开闭原则） |
| 边界与健壮性 | 15 | 空值、并发、异常、非法输入 |
| 代码风格 | 15 | 命名、常量、Javadoc、日志 |
