# 11-1 物料主数据享元

| 项目 | 内容 |
| --- | --- |
| 题号 | 11-1 |
| 设计模式 | 享元模式（Flyweight） |
| 难度 | 基础 |
| 建议用时 | 30 分钟 |
| 运行环境 | JDK 8，无数据库、无第三方依赖 |

## 1. 业务背景

订单行有 10 万行，每行都带物料名称、规格、单位、税率。这些字段大量重复（同一个物料出现几千次），内存吃紧。JDK8 的堆又不富裕，一次导出就能吃满。

## 2. 功能需求

1. `MaterialFlyweight`：`code/name/spec/unit/taxRate`，全部 `final`，不提供 setter（内在状态必须不可变）。
2. `MaterialFactory`：`Map<String, MaterialFlyweight>` 缓存，`get(code)` 复用并统计 `hit/miss`；物料不存在返回 null 或抛异常（自己定并注释）。
3. `OrderLine`：持有 `MaterialFlyweight` 引用 + 外在状态（行号、数量、单价）。
4. `Demo`：造 5 万个订单行但只有 20 个物料，打印 `factory.cacheSize()==20` 与命中率。
5. 用 `Runtime.getRuntime().totalMemory()-freeMemory()` 粗略对比'每行 new 一个物料'和'享元'的差异，并说明这个测量方式不精确。

## 3. 代码骨架

方法体全部是 `TODO`，需要你自己补全；类名、方法签名可以按需增删，但请不要把模式角色写丢。

| 类型 | 形态 | 职责 |
| --- | --- | --- |
| `MaterialFlyweight` | 类（final） | 物料享元（不可变内在状态） |
| `MaterialFactory` | 类 | 物料享元工厂 |
| `OrderLine` | 类 | 订单行（外在状态 + 享元引用） |
| `Demo` | 类 | 本题的演示入口，验收清单里的场景都在这里跑出来 |

目录结构：

```
01-material-master-data-flyweight/
├── README.md
├── run.sh
└── src/main/java/erp/flyweight/p1/
    ├── Demo.java
    ├── MaterialFactory.java
    ├── MaterialFlyweight.java
    └── OrderLine.java
```

## 4. 数据与运行

本题不依赖外部文件，样例数据直接写死在 Java 源码里（见 `Demo` 或常量类）。

```bash
# 先进入本题目录（就是 README 所在的这一层）
./run.sh
```

运行后按 `Demo` 里打印的顺序核对结果；建议在 `Demo` 里至少覆盖正常流程 + 1 个异常分支。

## 5. 验收清单

- [ ] `cacheSize()` 等于物料种类数（20），不是订单行数（5 万）
- [ ] 两个 `OrderLine` 引用同一个物料时 `==` 为 true
- [ ] `MaterialFlyweight` 没有任何 setter
- [ ] 命中率打印为 0.9996 之类（5 万行 / 20 种）
- [ ] Demo 打印两种方式的内存占用，并说明测量误差

## 6. 设计提示

- 享元对象必须不可变，否则一处修改影响所有引用——这是享元最容易踩的坑。
- 外在状态（数量、单价）留在 `OrderLine` 里，千万别塞进享元。

## 7. 常见错误（自查）

- 给 `MaterialFlyweight` 加了 setter，复用立刻变成 bug。
- 工厂每次 `get` 都 new 一个，缓存形同虚设（命中率永远是 0）。

## 8. 加分项

- 加 `clear()` 并讨论什么时候可以清缓存（物料主数据变更时）。

## 9. 提交与评审

完成后把 `src` 目录（或整个题目文件夹）发给我，我会按下面 5 个维度评分并给出改进建议：

| 维度 | 权重 | 关注点 |
| --- | --- | --- |
| 模式落地准确性 | 30 | 角色是否齐备、职责是否与 GoF 意图一致、有没有"为了用而用" |
| 职责划分 | 20 | 类间耦合、单一职责、依赖倒置 |
| 扩展性 | 20 | 新增一种实现/规则时是否需要改动已有代码（开闭原则） |
| 边界与健壮性 | 15 | 空值、并发、异常、非法输入 |
| 代码风格 | 15 | 命名、常量、Javadoc、日志 |
