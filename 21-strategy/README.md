# 21 策略模式（Strategy）

> 定义一系列算法，把它们封装起来并可以互相替换，让算法的变化独立于使用它的客户。

## 角色

- Strategy：算法接口
- ConcreteStrategy：具体算法
- Context：持有策略，把请求委托给它

## 本组三题

- **21-1 客户等级折扣策略**（基础，30 分钟）：`DiscountStrategy` 接口：`BigDecimal apply(BigDecimal amount)`、`String name()`。
- **21-2 库存分配策略（FIFO/效期/就近）**（进阶，55 分钟）：`AllocationStrategy` 接口：`List<Allocation> allocate(List<StockBatch> batches, int qty)`、`String name()`。
- **21-3 运费计算策略（参数化 + 配置驱动）**（综合，70 分钟）：`FreightStrategy` 接口：`BigDecimal calc(FreightContext ctx)`、`String code()`。

## 学习建议

1. 第一题是最朴素的算法替换；第二题策略要按数据特征选择；第三题策略带参数、从配置构造，是最常见的生产形态。
