# 16 迭代器模式（Iterator）

> 提供一种方法顺序访问聚合对象中的元素，而不暴露其内部表示。

## 角色

- Iterator：`hasNext/next/remove`
- Aggregate：`iterator()` 返回迭代器
- ConcreteIterator：具体遍历算法

## 本组三题

- **16-1 订单集合分页迭代器**（基础，30 分钟）：`PageIterator implements Iterator<List<Order>>`：`hasNext()`、`next()` 返回一页（末尾不足一页也要返回）。
- **16-2 BOM 树 DFS/BFS 迭代器**（进阶，55 分钟）：`BomNode`：`code/name/qty/children`，`addChild` 维护父子关系。
- **16-3 过滤迭代器与快照迭代器**（综合，65 分钟）：`OrderCollection implements Iterable<Order>`：`add/remove/snapshot()`，内部 `List<Order>`。

## 学习建议

1. 第一题实现标准 `Iterator`；第二题用迭代器替换递归（显式栈/队列），这是排查大 BOM 栈溢出的常用手段；第三题要处理并发修改与过滤组合。
