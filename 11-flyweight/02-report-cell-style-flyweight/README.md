# 11-2 报表单元格样式享元

| 项目 | 内容 |
| --- | --- |
| 题号 | 11-2 |
| 设计模式 | 享元模式（Flyweight） |
| 难度 | 进阶 |
| 建议用时 | 45 分钟 |
| 运行环境 | JDK 8，无数据库、无第三方依赖 |

## 1. 业务背景

导出 10 万行 × 12 列的报表，每个单元格都 `new` 一个 `CellStyle`（字体、边框、背景色、对齐），几十万个对象直接把内存打满，导出还没结束就 OOM。

## 2. 功能需求

1. `CellStyle`：`font/border/bgColor/align` 四个字段，全 final，**按值实现 `equals/hashCode`**（这是能当缓存 key 的前提）。
2. `StyleFactory.get(font, border, bg, align)` 用 `Map<CellStyle, CellStyle>` 复用，统计 `missCount`。
3. `Cell`：row、col、value、`CellStyle styleRef`（只存引用）。
4. `Sheet`：批量生成单元格，`styleUsage()` 统计不同样式数 vs 单元格数。
5. `Demo`：3 种样式 × 10 万单元格，验证缓存里只有 3 个样式对象，并打印复用率。

## 3. 代码骨架

方法体全部是 `TODO`，需要你自己补全；类名、方法签名可以按需增删，但请不要把模式角色写丢。

| 类型 | 形态 | 职责 |
| --- | --- | --- |
| `CellStyle` | 类（final） | 单元格样式（值对象，可共享） |
| `StyleFactory` | 类 | 样式工厂 |
| `Cell` | 类 | 单元格（外在状态 + 样式引用） |
| `Sheet` | 类 | 工作表 |
| `Demo` | 类 | 本题的演示入口，验收清单里的场景都在这里跑出来 |

目录结构：

```
02-report-cell-style-flyweight/
├── README.md
├── run.sh
└── src/main/java/erp/flyweight/p2/
    ├── Cell.java
    ├── CellStyle.java
    ├── Demo.java
    ├── Sheet.java
    └── StyleFactory.java
```

## 4. 数据与运行

本题不依赖外部文件，样例数据直接写死在 Java 源码里（见 `Demo` 或常量类）。

```bash
# 先进入本题目录（就是 README 所在的这一层）
./run.sh
```

运行后按 `Demo` 里打印的顺序核对结果；建议在 `Demo` 里至少覆盖正常流程 + 1 个异常分支。

## 5. 验收清单

- [ ] 10 万个单元格里只有 3 个 `CellStyle` 实例（`distinctStyles()==3`）
- [ ] `StyleFactory.poolSize()==3`，`missCount()==3`
- [ ] `equals/hashCode` 正确：两个字段相同的样式 `equals` 为 true（Demo 单独验证）
- [ ] 内存占用（可用 `Runtime` 粗测）明显低于每格 new 样式

## 6. 设计提示

- 享元做缓存 key 的前提是 `equals/hashCode` 正确，否则每次 `get` 都 miss，池子无限长。
- 样式字段少而取值集合小（3 种），所以才值得共享；如果每格都不一样，享元反而增加开销。

## 7. 常见错误（自查）

- `CellStyle` 没重写 `hashCode`，`HashMap` 里永远命中不了。
- 把 `row/col` 也放进 `CellStyle`，样式永远共享不了。

## 8. 加分项

- 用 `HashMap` 的 `computeIfAbsent` 重写工厂，比较代码量。

## 9. 提交与评审

完成后把 `src` 目录（或整个题目文件夹）发给我，我会按下面 5 个维度评分并给出改进建议：

| 维度 | 权重 | 关注点 |
| --- | --- | --- |
| 模式落地准确性 | 30 | 角色是否齐备、职责是否与 GoF 意图一致、有没有"为了用而用" |
| 职责划分 | 20 | 类间耦合、单一职责、依赖倒置 |
| 扩展性 | 20 | 新增一种实现/规则时是否需要改动已有代码（开闭原则） |
| 边界与健壮性 | 15 | 空值、并发、异常、非法输入 |
| 代码风格 | 15 | 命名、常量、Javadoc、日志 |
