# 16-3 过滤迭代器与快照迭代器

| 项目 | 内容 |
| --- | --- |
| 题号 | 16-3 |
| 设计模式 | 迭代器模式（Iterator） |
| 难度 | 综合 |
| 建议用时 | 65 分钟 |
| 运行环境 | JDK 8，无数据库、无第三方依赖 |

## 1. 业务背景

订单集合要支持'按状态过滤遍历''快照遍历（遍历期间集合被改也不受影响）''多条件组合过滤'。现在业务代码边遍历边删除，隔三差五抛 `ConcurrentModificationException`，线上日志全是这个。

## 2. 功能需求

1. `OrderCollection implements Iterable<Order>`：`add/remove/snapshot()`，内部 `List<Order>`。
2. `FilterIterator<T>`：装饰另一个 `Iterator<T>`，只返回满足 `Predicate<T>` 的元素（`hasNext` 要预读）。
3. `SnapshotIterator<T>`：遍历快照副本，不感知后续修改。
4. `OrderCollection.filter(Predicate<Order>)` 返回 `Iterable<Order>`，支持链式组合两个 `Predicate`。
5. `Demo`：遍历时删除元素，验证普通迭代器抛 CME、快照迭代器不抛；再用两个条件组合过滤打印结果。

## 3. 代码骨架

方法体全部是 `TODO`，需要你自己补全；类名、方法签名可以按需增删，但请不要把模式角色写丢。

| 类型 | 形态 | 职责 |
| --- | --- | --- |
| `Order` | 类 | 订单 |
| `FilterIterator` | 类 | 过滤迭代器（装饰器） |
| `SnapshotIterator` | 类 | 快照迭代器 |
| `OrderCollection` | 类 | 订单集合（聚合） |
| `Demo` | 类 | 本题的演示入口，验收清单里的场景都在这里跑出来 |

目录结构：

```
03-filtering-and-snapshot-iterator/
├── README.md
├── run.sh
└── src/main/java/erp/iterator/p3/
    ├── Demo.java
    ├── FilterIterator.java
    ├── Order.java
    ├── OrderCollection.java
    └── SnapshotIterator.java
```

## 4. 数据与运行

本题不依赖外部文件，样例数据直接写死在 Java 源码里（见 `Demo` 或常量类）。

```bash
# 先进入本题目录（就是 README 所在的这一层）
./run.sh
```

运行后按 `Demo` 里打印的顺序核对结果；建议在 `Demo` 里至少覆盖正常流程 + 1 个异常分支。

## 5. 验收清单

- [ ] 遍历中 `remove` 时，普通迭代器抛 ConcurrentModificationException
- [ ] 同一场景用 `snapshot()` 遍历不抛异常，且遍历到的是删除前的数据
- [ ] `filter(status=PAID).filter(amount>1000)` 组合生效
- [ ] `FilterIterator.hasNext()` 连续调用多次结果一致（无副作用）
- [ ] `next()` 在没有元素时抛 NoSuchElementException 而不是返回 null

## 6. 设计提示

- 过滤迭代器的关键是 `hasNext` 的预读（lookahead），否则 `next()` 会返回不该返回的元素。
- 快照迭代器复制的是列表结构，元素如果可变仍会共享——本题 `Order` 不可变所以安全。

## 7. 常见错误（自查）

- 在增强 for 里 `collection.remove(...)`，直接 CME。
- `FilterIterator.next()` 里再判断一次 `hasNext`，导致跳元素。

## 8. 加分项

- 写一个 `PagingFilterIterator`，把分页与过滤合起来（真实报表常见需求）。

## 9. 提交与评审

完成后把 `src` 目录（或整个题目文件夹）发给我，我会按下面 5 个维度评分并给出改进建议：

| 维度 | 权重 | 关注点 |
| --- | --- | --- |
| 模式落地准确性 | 30 | 角色是否齐备、职责是否与 GoF 意图一致、有没有"为了用而用" |
| 职责划分 | 20 | 类间耦合、单一职责、依赖倒置 |
| 扩展性 | 20 | 新增一种实现/规则时是否需要改动已有代码（开闭原则） |
| 边界与健壮性 | 15 | 空值、并发、异常、非法输入 |
| 代码风格 | 15 | 命名、常量、Javadoc、日志 |
