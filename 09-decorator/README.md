# 09 装饰器模式（Decorator）

> 动态地给对象附加职责，比继承更灵活；多个装饰器可以任意组合，而且组合顺序会影响结果。

## 角色

- Component：统一接口
- ConcreteComponent：被装饰的基础对象
- Decorator：持有 Component 并实现同一接口
- ConcreteDecorator：附加具体职责

## 本组三题

- **09-1 成交价计算装饰链**（基础，35 分钟）：`PriceCalculator` 接口：`BigDecimal calc(OrderContext ctx)`、`String describe()`。
- **09-2 报表导出装饰：日志/水印/压缩/加密**（进阶，55 分钟）：`ReportExporter` 接口：`byte[] export(ReportData data)`、`String describe()`。
- **09-3 库存服务装饰：缓存/重试/审计/限流**（综合，70 分钟）：`StockQueryService` 接口：`int query(String item, String wh)`、`void deduct(String item, String wh, int qty)`。

## 学习建议

1. 第一题练'链式叠加 + 调用被装饰对象'；第二题的关键是'顺序错了结果就对不了'；第三题把缓存、重试、限流叠在一起，体会顺序对系统行为的影响。
