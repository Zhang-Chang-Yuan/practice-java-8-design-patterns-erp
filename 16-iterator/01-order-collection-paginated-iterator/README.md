# 16-1 订单集合分页迭代器

| 项目 | 内容 |
| --- | --- |
| 题号 | 16-1 |
| 设计模式 | 迭代器模式（Iterator） |
| 难度 | 基础 |
| 建议用时 | 30 分钟 |
| 运行环境 | JDK 8，无数据库、无第三方依赖 |

## 1. 业务背景

报表要按 100 条一页遍历 10 万订单，业务代码里到处 `subList`，一不留神就 `IndexOutOfBounds`，而且每处都要自己算页数。

## 2. 功能需求

1. `PageIterator implements Iterator<List<Order>>`：`hasNext()`、`next()` 返回一页（末尾不足一页也要返回）。
2. `OrderRepository`：内部 `List<Order>`，`iterator(int pageSize)` 返回分页迭代器。
3. `remove()` 必须抛 `UnsupportedOperationException`。
4. `pageSize <= 0` 抛 `IllegalArgumentException`；空集合时 `hasNext()` 立即为 false。
5. `Demo`：250 条数据 pageSize=100，打印 3 页的数量（100/100/50）。

## 3. 代码骨架

方法体全部是 `TODO`，需要你自己补全；类名、方法签名可以按需增删，但请不要把模式角色写丢。

| 类型 | 形态 | 职责 |
| --- | --- | --- |
| `Order` | 类 | 订单 |
| `PageIterator` | 类 | 分页迭代器 |
| `OrderRepository` | 类 | 订单仓储 |
| `Demo` | 类 | 本题的演示入口，验收清单里的场景都在这里跑出来 |

目录结构：

```
01-order-collection-paginated-iterator/
├── README.md
├── run.sh
└── src/main/java/erp/iterator/p1/
    ├── Demo.java
    ├── Order.java
    ├── OrderRepository.java
    └── PageIterator.java
```

## 4. 数据与运行

本题不依赖外部文件，样例数据直接写死在 Java 源码里（见 `Demo` 或常量类）。

```bash
# 先进入本题目录（就是 README 所在的这一层）
./run.sh
```

运行后按 `Demo` 里打印的顺序核对结果；建议在 `Demo` 里至少覆盖正常流程 + 1 个异常分支。

## 5. 验收清单

- [ ] 250 条数据遍历出 3 页，数量 100/100/50
- [ ] 最后一页不会越界，也不会返回空列表
- [ ] `remove()` 抛 UnsupportedOperationException
- [ ] pageSize=0 抛 IllegalArgumentException
- [ ] 空仓储遍历 0 次

## 6. 设计提示

- `next()` 要更新 cursor，`hasNext()` 不能有副作用。
- 用 `forEachRemaining` 时 JDK8 已经有默认实现，不用自己写。

## 7. 常见错误（自查）

- `hasNext` 里 `cursor++`，导致跳页。
- `next` 返回 `subList` 视图，调用方改动会影响原集合。

## 8. 加分项

- 给 `PageIterator` 加 `totalPages()` 与 `currentPage()`。

## 9. 提交与评审

完成后把 `src` 目录（或整个题目文件夹）发给我，我会按下面 5 个维度评分并给出改进建议：

| 维度 | 权重 | 关注点 |
| --- | --- | --- |
| 模式落地准确性 | 30 | 角色是否齐备、职责是否与 GoF 意图一致、有没有"为了用而用" |
| 职责划分 | 20 | 类间耦合、单一职责、依赖倒置 |
| 扩展性 | 20 | 新增一种实现/规则时是否需要改动已有代码（开闭原则） |
| 边界与健壮性 | 15 | 空值、并发、异常、非法输入 |
| 代码风格 | 15 | 命名、常量、Javadoc、日志 |
