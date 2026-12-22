# 05-2 BOM 多级结构深拷贝

| 项目 | 内容 |
| --- | --- |
| 题号 | 05-2 |
| 设计模式 | 原型模式（Prototype） |
| 难度 | 进阶 |
| 建议用时 | 50 分钟 |
| 运行环境 | JDK 8，无数据库、无第三方依赖 |

## 1. 业务背景

新品 BOM 通常从老产品复制再改。BOM 是多级树（成品→半成品→原材料），浅拷贝会让新旧 BOM 共享子节点——改新 BOM 的用量，老产品的用量也跟着变，直接报废一批料。

## 2. 功能需求

1. `BomNode`：`code/name/qty/parent/children`；`addChild(BomNode)` 要维护 parent 引用（子节点已有 parent 时先摘除或抛异常，自己定）。
2. `deepClone()`：递归克隆整棵树，克隆体的 parent 必须指向克隆出来的父节点，不能指向原树。
3. `totalQtyOf(String materialCode)`：按层级累乘用量，统计某物料在整棵树里的总需求。
4. `printTree()`：缩进打印层级，便于对照两棵树。
5. `Demo`：建 3 层 BOM（成品 A → 半成品 B×2 → 原料 C×3），克隆后改克隆体 B 的用量，打印两棵树的 C 总需求，证明隔离。

## 3. 代码骨架

方法体全部是 `TODO`，需要你自己补全；类名、方法签名可以按需增删，但请不要把模式角色写丢。

| 类型 | 形态 | 职责 |
| --- | --- | --- |
| `BomNode` | 类 | BOM 节点（可深克隆） |
| `Demo` | 类 | 本题的演示入口，验收清单里的场景都在这里跑出来 |

目录结构：

```
02-bom-multi-level-deep-copy/
├── README.md
├── run.sh
└── src/main/java/erp/prototype/p2/
    ├── BomNode.java
    └── Demo.java
```

## 4. 数据与运行

本题不依赖外部文件，样例数据直接写死在 Java 源码里（见 `Demo` 或常量类）。

```bash
# 先进入本题目录（就是 README 所在的这一层）
./run.sh
```

运行后按 `Demo` 里打印的顺序核对结果；建议在 `Demo` 里至少覆盖正常流程 + 1 个异常分支。

## 5. 验收清单

- [ ] 克隆体根节点的 `parent` 为 null，克隆子节点的 `parent` 指向克隆体
- [ ] 改克隆体中间层的 qty 后，原树 C 的总需求不变
- [ ] `totalQtyOf` 对多层（A→B×2→C×3）算出 6
- [ ] `printTree` 能看出两棵树的层级差异

## 6. 设计提示

- 递归克隆时先 `new BomNode` 再处理 children，最后统一修 parent，比边克隆边挂 parent 更不容易错。
- 累乘统计用 `BigDecimal` 的 `multiply`，别用 double。

## 7. 常见错误（自查）

- `deepClone` 里复用同一批 child 对象，parent 还指向原树。
- `addChild` 只 `children.add` 不设 parent，后面 `getParent()` 全是 null。

## 8. 加分项

- 加 `findPath(String code)` 返回从根到该节点的路径（编码展开时很有用）。

## 9. 提交与评审

完成后把 `src` 目录（或整个题目文件夹）发给我，我会按下面 5 个维度评分并给出改进建议：

| 维度 | 权重 | 关注点 |
| --- | --- | --- |
| 模式落地准确性 | 30 | 角色是否齐备、职责是否与 GoF 意图一致、有没有"为了用而用" |
| 职责划分 | 20 | 类间耦合、单一职责、依赖倒置 |
| 扩展性 | 20 | 新增一种实现/规则时是否需要改动已有代码（开闭原则） |
| 边界与健壮性 | 15 | 空值、并发、异常、非法输入 |
| 代码风格 | 15 | 命名、常量、Javadoc、日志 |
