# 08-1 组织架构树统计

| 项目 | 内容 |
| --- | --- |
| 题号 | 08-1 |
| 设计模式 | 组合模式（Composite） |
| 难度 | 基础 |
| 建议用时 | 30 分钟 |
| 运行环境 | JDK 8，无数据库、无第三方依赖 |

## 1. 业务背景

HR 要按部门树统计人数和人力预算。部门可以无限嵌套（集团→事业部→工厂→车间→班组），叶子是员工。业务方经常直接问'制造事业部一共多少人、多少预算'，不能让他们自己去遍历。

## 2. 功能需求

1. `OrgUnit` 抽象：`String name()`、`int headcount()`、`BigDecimal monthlyBudget()`、`void print(String indent)`。
2. `Employee`（叶子）：姓名、岗位、月薪 → headcount=1，budget=月薪。
3. `Department`（容器）：`add/remove/children`，headcount 与 budget 递归汇总；`add` 要防重复与 null。
4. `Department.find(String name)` 递归查找，找不到返回 null；`pathOf(String name)` 返回从根到该部门的路径（加分项）。
5. `Demo` 建 4 层树，打印缩进结构 + 根节点汇总值。

## 3. 代码骨架

方法体全部是 `TODO`，需要你自己补全；类名、方法签名可以按需增删，但请不要把模式角色写丢。

| 类型 | 形态 | 职责 |
| --- | --- | --- |
| `OrgUnit` | 抽象类 | 组织单元（叶子与容器的统一接口） |
| `Employee` | 类 | 员工（叶子） |
| `Department` | 类 | 部门（容器） |
| `Demo` | 类 | 本题的演示入口，验收清单里的场景都在这里跑出来 |

目录结构：

```
01-organization-structure-tree-statistics/
├── README.md
├── run.sh
└── src/main/java/erp/composite/p1/
    ├── Demo.java
    ├── Department.java
    ├── Employee.java
    └── OrgUnit.java
```

## 4. 数据与运行

本题不依赖外部文件，样例数据直接写死在 Java 源码里（见 `Demo` 或常量类）。

```bash
# 先进入本题目录（就是 README 所在的这一层）
./run.sh
```

运行后按 `Demo` 里打印的顺序核对结果；建议在 `Demo` 里至少覆盖正常流程 + 1 个异常分支。

## 5. 验收清单

- [ ] 根节点人数等于所有员工数（4 层树 8 个人）
- [ ] `Employee.add(...)` 抛 UnsupportedOperationException
- [ ] `print` 输出能看出层级（缩进 2 空格一层）
- [ ] `find` 能找到第 4 层的班组，找不到返回 null

## 6. 设计提示

- 统一接口里给 `add/remove` 一个默认抛异常的实现，叶子就不用写空方法了（这是组合模式的标准简化）。
- 递归汇总用 `stream().map(...).reduce(BigDecimal.ZERO, BigDecimal::add)` 更简洁。

## 7. 常见错误（自查）

- 容器里 `headcount()` 又调 `children.size()`，把部门数量当人数。
- `add` 不校验重复，同一个员工被加两次，人数虚高。

## 8. 加分项

- `pathOf(name)` 返回 '集团/制造事业部/一厂/装配车间'。

## 9. 提交与评审

完成后把 `src` 目录（或整个题目文件夹）发给我，我会按下面 5 个维度评分并给出改进建议：

| 维度 | 权重 | 关注点 |
| --- | --- | --- |
| 模式落地准确性 | 30 | 角色是否齐备、职责是否与 GoF 意图一致、有没有"为了用而用" |
| 职责划分 | 20 | 类间耦合、单一职责、依赖倒置 |
| 扩展性 | 20 | 新增一种实现/规则时是否需要改动已有代码（开闭原则） |
| 边界与健壮性 | 15 | 空值、并发、异常、非法输入 |
| 代码风格 | 15 | 命名、常量、Javadoc、日志 |
