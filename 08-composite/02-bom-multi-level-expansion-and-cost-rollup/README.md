# 08-2 BOM 多级展开与成本滚加

| 项目 | 内容 |
| --- | --- |
| 题号 | 08-2 |
| 设计模式 | 组合模式（Composite） |
| 难度 | 进阶 |
| 建议用时 | 50 分钟 |
| 运行环境 | JDK 8，无数据库、无第三方依赖 |

## 1. 业务背景

成本会计要按 BOM 逐层滚加成本：采购件取最新单价，自制件 = 子件成本 × 用量之和 + 人工费。BOM 层级不定，有的物料既是采购件也会被当成自制件的子件；老系统只会算一层，导致成本少算了 30%。

## 2. 功能需求

1. `BomComponent` 抽象：`String code()`、`BigDecimal unitCost()`、`BigDecimal totalCost(BigDecimal qty)`、`void explode(int level, BigDecimal parentQty, List<String> out)`。
2. `Material`（叶子，采购件）：单价，`unitCost()` 返回单价。
3. `Assembly`（容器，自制件）：`add(BomComponent child, BigDecimal qty)` + `laborCost`，`unitCost()` = Σ(child.unitCost × qty) + laborCost。
4. `explode` 输出层展开清单（缩进 + 累乘用量），例如 `A x1 /  B x2 /    C x6`。
5. `Demo`：3 层 BOM（A→B×2、B→C×3、B→D×1），打印展开清单与 A 的总成本。

## 3. 代码骨架

方法体全部是 `TODO`，需要你自己补全；类名、方法签名可以按需增删，但请不要把模式角色写丢。

| 类型 | 形态 | 职责 |
| --- | --- | --- |
| `BomComponent` | 抽象类 | BOM 组件（采购件与自制件的统一接口） |
| `Material` | 类 | 采购件（叶子） |
| `Assembly` | 类 | 自制件（容器） |
| `Demo` | 类 | 本题的演示入口，验收清单里的场景都在这里跑出来 |

目录结构：

```
02-bom-multi-level-expansion-and-cost-rollup/
├── README.md
├── run.sh
└── src/main/java/erp/composite/p2/
    ├── Assembly.java
    ├── BomComponent.java
    ├── Demo.java
    └── Material.java
```

## 4. 数据与运行

本题不依赖外部文件，样例数据直接写死在 Java 源码里（见 `Demo` 或常量类）。

```bash
# 先进入本题目录（就是 README 所在的这一层）
./run.sh
```

运行后按 `Demo` 里打印的顺序核对结果；建议在 `Demo` 里至少覆盖正常流程 + 1 个异常分支。

## 5. 验收清单

- [ ] 展开清单层级正确：A x1 / B x2 / C x6 / D x2
- [ ] `Assembly.unitCost()` 含人工费且递归多层
- [ ] `add` 传 qty=0 被拒绝
- [ ] 总成本与手工计算一致（在 README 里写下你的算式）

## 6. 设计提示

- `LinkedHashMap<BomComponent, BigDecimal>` 让'子件 + 用量'绑在一起，比两个平行 List 安全。
- `explode` 的 `parentQty` 是累乘值，不是本层用量，注意别忘记乘。

## 7. 常见错误（自查）

- `unitCost()` 里对叶子也加了 laborCost，采购件成本虚高。
- 用 `double` 做成本卷积，最后一层差几分钱，报表对不上。

## 8. 加分项

- 支持'替代料'：一个子件有多个候选，取成本最低的。

## 9. 提交与评审

完成后把 `src` 目录（或整个题目文件夹）发给我，我会按下面 5 个维度评分并给出改进建议：

| 维度 | 权重 | 关注点 |
| --- | --- | --- |
| 模式落地准确性 | 30 | 角色是否齐备、职责是否与 GoF 意图一致、有没有"为了用而用" |
| 职责划分 | 20 | 类间耦合、单一职责、依赖倒置 |
| 扩展性 | 20 | 新增一种实现/规则时是否需要改动已有代码（开闭原则） |
| 边界与健壮性 | 15 | 空值、并发、异常、非法输入 |
| 代码风格 | 15 | 命名、常量、Javadoc、日志 |
