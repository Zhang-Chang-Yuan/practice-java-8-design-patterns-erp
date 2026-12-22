# 16-2 BOM 树 DFS/BFS 迭代器

| 项目 | 内容 |
| --- | --- |
| 题号 | 16-2 |
| 设计模式 | 迭代器模式（Iterator） |
| 难度 | 进阶 |
| 建议用时 | 55 分钟 |
| 运行环境 | JDK 8，无数据库、无第三方依赖 |

## 1. 业务背景

BOM 展开要支持两种遍历：深度优先（按层级展开，生产领料用）和广度优先（按层统计，成本卷积用）。现在递归写在业务代码里，两份逻辑还各写了一遍，BOM 深了会栈溢出。

## 2. 功能需求

1. `BomNode`：`code/name/qty/children`，`addChild` 维护父子关系。
2. `BomIterator implements Iterator<BomNode>`：构造参数指定 `Traversal.DFS/BFS`，内部用 `Deque` 显式栈/队列，**禁止递归**。
3. `BomTree implements Iterable<BomNode>`：`iterator()` 默认 DFS，`iterator(Traversal)` 可指定；`levelOf(node)` 返回层级。
4. 遍历时必须能区分层级（`Demo` 里用 `levelOf` 缩进打印）。
5. `Demo`：3 层 BOM 打印 DFS 与 BFS 两种顺序，节点数一致。

## 3. 代码骨架

方法体全部是 `TODO`，需要你自己补全；类名、方法签名可以按需增删，但请不要把模式角色写丢。

| 类型 | 形态 | 职责 |
| --- | --- | --- |
| `BomNode` | 类 | BOM 节点 |
| `BomIterator` | 类 | 树迭代器（DFS/BFS） |
| `BomTree` | 类 | BOM 树（Iterable） |
| `Demo` | 类 | 本题的演示入口，验收清单里的场景都在这里跑出来 |

目录结构：

```
02-bom-tree-dfs-bfs-iterator/
├── README.md
├── run.sh
└── src/main/java/erp/iterator/p2/
    ├── BomIterator.java
    ├── BomNode.java
    ├── BomTree.java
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

- [ ] DFS 顺序：A, B, B1, B2, C（子树连续）
- [ ] BFS 顺序：A, B, C, B1, B2（按层）
- [ ] 两种遍历节点数一致
- [ ] 代码里没有递归调用（自查 grep 方法名）
- [ ] `levelOf` 对第 3 层节点返回 2

## 6. 设计提示

- DFS 用 `Deque` 当栈，注意**逆序**压入子节点才能保持原顺序。
- BFS 用 `ArrayDeque` 当队列（`addLast` + `pollFirst`）。

## 7. 常见错误（自查）

- DFS 正序压栈，打印出来子节点顺序是反的。
- `levelOf` 用递归，深树还是栈溢出。

## 8. 加分项

- 加 `PostOrderIterator`（后序遍历，删除节点时用）。

## 9. 提交与评审

完成后把 `src` 目录（或整个题目文件夹）发给我，我会按下面 5 个维度评分并给出改进建议：

| 维度 | 权重 | 关注点 |
| --- | --- | --- |
| 模式落地准确性 | 30 | 角色是否齐备、职责是否与 GoF 意图一致、有没有"为了用而用" |
| 职责划分 | 20 | 类间耦合、单一职责、依赖倒置 |
| 扩展性 | 20 | 新增一种实现/规则时是否需要改动已有代码（开闭原则） |
| 边界与健壮性 | 15 | 空值、并发、异常、非法输入 |
| 代码风格 | 15 | 命名、常量、Javadoc、日志 |
