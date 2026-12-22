# 23-2 BOM 成本与清单导出双访问者

| 项目 | 内容 |
| --- | --- |
| 题号 | 23-2 |
| 设计模式 | 访问者模式（Visitor） |
| 难度 | 进阶 |
| 建议用时 | 55 分钟 |
| 运行环境 | JDK 8，无数据库、无第三方依赖 |

## 1. 业务背景

BOM 节点要支持两种操作：成本卷积（递归汇总，需要处理层级用量）和导出清单（按层级缩进）。以后还要加'合规检查'（是否含禁用物质）。元素结构稳定，操作经常加。

## 2. 功能需求

1. `BomElement` 接口：`void accept(BomVisitor v)`、`String code()`。
2. 元素：`MaterialNode`（采购件，单价 + 用量）、`AssemblyNode`（自制件，子件列表 + 人工费）。
3. `BomVisitor`：`visit(MaterialNode)`、`visit(AssemblyNode)`。
4. `CostVisitor`：用栈维护'当前路径的用量累乘'，返回总成本；访问者内部要能处理递归。
5. `ExportVisitor`：输出缩进清单，每行 `层级 编码 名称 用量`。
6. `Demo`：一棵 3 层树，两个访问者各跑一次，成本与清单都能对上。

## 3. 代码骨架

方法体全部是 `TODO`，需要你自己补全；类名、方法签名可以按需增删，但请不要把模式角色写丢。

| 类型 | 形态 | 职责 |
| --- | --- | --- |
| `BomElement` | 接口 | BOM 元素 |
| `MaterialNode` | 类 | 采购件 |
| `AssemblyNode` | 类 | 自制件 |
| `BomVisitor` | 接口 | BOM 访问者 |
| `CostVisitor` | 类 | 成本访问者 |
| `ExportVisitor` | 类 | 清单导出访问者 |
| `Demo` | 类 | 本题的演示入口，验收清单里的场景都在这里跑出来 |

目录结构：

```
02-bom-cost-and-list-export-dual-visitor/
├── README.md
├── run.sh
└── src/main/java/erp/visitor/p2/
    ├── AssemblyNode.java
    ├── BomElement.java
    ├── BomVisitor.java
    ├── CostVisitor.java
    ├── Demo.java
    ├── ExportVisitor.java
    └── MaterialNode.java
```

## 4. 数据与运行

本题不依赖外部文件，样例数据直接写死在 Java 源码里（见 `Demo` 或常量类）。

```bash
# 先进入本题目录（就是 README 所在的这一层）
./run.sh
```

运行后按 `Demo` 里打印的顺序核对结果；建议在 `Demo` 里至少覆盖正常流程 + 1 个异常分支。

## 5. 验收清单

- [ ] 导出清单层级正确（A / B / C / D 缩进清晰）
- [ ] 成本与手工计算一致（含人工费与用量累乘）
- [ ] 两个访问者都不需要元素类提供'成本'或'导出'方法
- [ ] 新增 `ComplianceVisitor` 不改元素类
- [ ] `CostVisitor` 访问结束后栈为空（Demo 里断言/打印）

## 6. 设计提示

- 访问者处理递归结构时，通常需要自己维护栈（层级、用量、路径）。
- `visit(AssemblyNode)` 里必须显式递归子件的 accept，访问者不会自动遍历。

## 7. 常见错误（自查）

- `visit(AssemblyNode)` 忘了递归，只统计了第一层。
- 用量累乘用 `qtyStack.peek()` 而不 pop，兄弟节点之间互相污染。

## 8. 加分项

- 加 `ComplianceVisitor`：检查是否含禁用物质编码（前缀 `X`）。

## 9. 提交与评审

完成后把 `src` 目录（或整个题目文件夹）发给我，我会按下面 5 个维度评分并给出改进建议：

| 维度 | 权重 | 关注点 |
| --- | --- | --- |
| 模式落地准确性 | 30 | 角色是否齐备、职责是否与 GoF 意图一致、有没有"为了用而用" |
| 职责划分 | 20 | 类间耦合、单一职责、依赖倒置 |
| 扩展性 | 20 | 新增一种实现/规则时是否需要改动已有代码（开闭原则） |
| 边界与健壮性 | 15 | 空值、并发、异常、非法输入 |
| 代码风格 | 15 | 命名、常量、Javadoc、日志 |
