# 08-3 菜单权限树与勾选传播

| 项目 | 内容 |
| --- | --- |
| 题号 | 08-3 |
| 设计模式 | 组合模式（Composite） |
| 难度 | 综合 |
| 建议用时 | 65 分钟 |
| 运行环境 | JDK 8，无数据库、无第三方依赖 |

## 1. 业务背景

权限系统里菜单是树（模块→菜单→按钮），角色勾选后要算出'所有叶子权限码'用于鉴权；前端还要一次性拿到整棵树并显示勾选状态。最麻烦的是半选：父节点只有部分子节点被选中时要显示半选（否则运营根本不知道自己漏配了哪个按钮）。

## 2. 功能需求

1. `MenuNode` 抽象：`id/name/parent`、`isLeaf()`、`add(MenuNode)`（叶子调用抛异常）、`List<String> permissionCodes()`、`int checkState()`、`setChecked(boolean)`、`render(StringBuilder sb, int level)`。
2. `MenuItem`（容器，模块/菜单）、`MenuButton`（叶子，带 permissionCode）。
3. `CheckState` 常量类：`UNCHECKED=0`、`CHECKED=1`、`PARTIAL=2`，并提供 `String nameOf(int)`。
4. 勾选传播：`setChecked(true)` 要向下传到所有子孙；父节点状态由子节点决定（全选=CHECKED、部分=PARTIAL、全不选=UNCHECKED），要向上冒泡到根。
5. `permissionCodes()`：容器返回所有叶子权限码合集；勾选状态下只返回被勾选的。
6. `Demo`：勾选一个中间菜单，打印每个节点的状态与最终权限码集合。

## 3. 代码骨架

方法体全部是 `TODO`，需要你自己补全；类名、方法签名可以按需增删，但请不要把模式角色写丢。

| 类型 | 形态 | 职责 |
| --- | --- | --- |
| `CheckState` | 类（final） | 勾选状态常量 |
| `MenuNode` | 抽象类 | 菜单节点（统一接口） |
| `MenuButton` | 类 | 按钮（叶子，带权限码） |
| `MenuItem` | 类 | 菜单/模块（容器） |
| `Demo` | 类 | 本题的演示入口，验收清单里的场景都在这里跑出来 |

目录结构：

```
03-menu-permission-tree-and-check-propagation/
├── README.md
├── run.sh
└── src/main/java/erp/composite/p3/
    ├── CheckState.java
    ├── Demo.java
    ├── MenuButton.java
    ├── MenuItem.java
    └── MenuNode.java
```

## 4. 数据与运行

本题不依赖外部文件，样例数据直接写死在 Java 源码里（见 `Demo` 或常量类）。

```bash
# 先进入本题目录（就是 README 所在的这一层）
./run.sh
```

运行后按 `Demo` 里打印的顺序核对结果；建议在 `Demo` 里至少覆盖正常流程 + 1 个异常分支。

## 5. 验收清单

- [ ] 勾选一个中间菜单后，它下面所有按钮都是 CHECKED，祖先变 PARTIAL（若有兄弟未选）
- [ ] 只勾一个按钮时，父菜单显示 PARTIAL 而不是 CHECKED
- [ ] `permissionCodes()` 只返回已勾选的叶子权限码
- [ ] `MenuButton.add(...)` 抛 UnsupportedOperationException
- [ ] `render` 输出能直接看出每个节点的状态

## 6. 设计提示

- 状态传播是双向的：向下是'父决定子'，向上是'子决定父'，两个方向都要写，否则树会不同步。
- `checkState()` 用 `children.stream().mapToInt(MenuNode::checkState)` 统计 0/1/2 的个数，逻辑最清晰。

## 7. 常见错误（自查）

- 只向下传播，父节点状态永远滞后。
- `permissionCodes()` 里把未勾选的也算进去，鉴权直接放行。
- `add` 时忘了设置 `child.parent = this`，向上冒泡无处可去。

## 8. 加分项

- 支持'取消勾选'的级联（父取消 → 子孙全取消）。

## 9. 提交与评审

完成后把 `src` 目录（或整个题目文件夹）发给我，我会按下面 5 个维度评分并给出改进建议：

| 维度 | 权重 | 关注点 |
| --- | --- | --- |
| 模式落地准确性 | 30 | 角色是否齐备、职责是否与 GoF 意图一致、有没有"为了用而用" |
| 职责划分 | 20 | 类间耦合、单一职责、依赖倒置 |
| 扩展性 | 20 | 新增一种实现/规则时是否需要改动已有代码（开闭原则） |
| 边界与健壮性 | 15 | 空值、并发、异常、非法输入 |
| 代码风格 | 15 | 命名、常量、Javadoc、日志 |
