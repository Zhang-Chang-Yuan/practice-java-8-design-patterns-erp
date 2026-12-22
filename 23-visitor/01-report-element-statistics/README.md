# 23-1 报表元素统计

| 项目 | 内容 |
| --- | --- |
| 题号 | 23-1 |
| 设计模式 | 访问者模式（Visitor） |
| 难度 | 基础 |
| 建议用时 | 30 分钟 |
| 运行环境 | JDK 8，无数据库、无第三方依赖 |

## 1. 业务背景

报表由文本块、表格、图表组成，要统计字符数、单元格数、图元数。以后还要加'导出 HTML''检查空数据'——每加一个功能就要改三个元素类，元素类越来越胖。

## 2. 功能需求

1. `ReportElement` 接口：`void accept(ElementVisitor v)`、`String getName()`。
2. 三个元素：`TextBlock`（内容）、`TableElement`（行×列）、`ChartElement`（图元列表）。
3. `ElementVisitor` 接口：`visit(TextBlock)`、`visit(TableElement)`、`visit(ChartElement)`。
4. `StatisticsVisitor`：统计元素个数、总字符数、总单元格数、总图元数。
5. `Demo`：三种元素各 2 个，打印统计结果；再加一个 `HtmlVisitor`（加分）不改元素类。

## 3. 代码骨架

方法体全部是 `TODO`，需要你自己补全；类名、方法签名可以按需增删，但请不要把模式角色写丢。

| 类型 | 形态 | 职责 |
| --- | --- | --- |
| `ReportElement` | 接口 | 报表元素 |
| `TextBlock` | 类 | 文本块 |
| `TableElement` | 类 | 表格 |
| `ChartElement` | 类 | 图表 |
| `ElementVisitor` | 接口 | 元素访问者 |
| `StatisticsVisitor` | 类 | 统计访问者 |
| `Demo` | 类 | 本题的演示入口，验收清单里的场景都在这里跑出来 |

目录结构：

```
01-report-element-statistics/
├── README.md
├── run.sh
└── src/main/java/erp/visitor/p1/
    ├── ChartElement.java
    ├── Demo.java
    ├── ElementVisitor.java
    ├── ReportElement.java
    ├── StatisticsVisitor.java
    ├── TableElement.java
    └── TextBlock.java
```

## 4. 数据与运行

本题不依赖外部文件，样例数据直接写死在 Java 源码里（见 `Demo` 或常量类）。

```bash
# 先进入本题目录（就是 README 所在的这一层）
./run.sh
```

运行后按 `Demo` 里打印的顺序核对结果；建议在 `Demo` 里至少覆盖正常流程 + 1 个异常分支。

## 5. 验收清单

- [ ] 统计结果与手工计算一致（2 文本 + 2 表格 + 2 图表）
- [ ] 每个元素的 `accept` 都是 `v.visit(this)` 一行
- [ ] 新增 `HtmlVisitor` 不改任何元素类
- [ ] 元素类里没有任何统计逻辑（只有数据与 accept）

## 6. 设计提示

- 双分派：`element.accept(visitor)` → `visitor.visit(this)`，`this` 的静态类型决定了调用哪个重载。
- 元素类里只留数据 + accept，业务逻辑全部搬到访问者。

## 7. 常见错误（自查）

- `accept` 里写 `if (v instanceof StatisticsVisitor)`，双分派就废了。
- 元素类里加 `int totalChars()`，又回到'改元素'的老路。

## 8. 加分项

- 加 `HtmlVisitor`，统计'新增操作时改了几个类'（答案是 1 个）。

## 9. 提交与评审

完成后把 `src` 目录（或整个题目文件夹）发给我，我会按下面 5 个维度评分并给出改进建议：

| 维度 | 权重 | 关注点 |
| --- | --- | --- |
| 模式落地准确性 | 30 | 角色是否齐备、职责是否与 GoF 意图一致、有没有"为了用而用" |
| 职责划分 | 20 | 类间耦合、单一职责、依赖倒置 |
| 扩展性 | 20 | 新增一种实现/规则时是否需要改动已有代码（开闭原则） |
| 边界与健壮性 | 15 | 空值、并发、异常、非法输入 |
| 代码风格 | 15 | 命名、常量、Javadoc、日志 |
