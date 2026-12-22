# 12 代理模式（Proxy）

> 为其他对象提供一种代理以控制对这个对象的访问：可以加权限、加日志、延迟加载、加缓存，而业务对象保持干净。

## 角色

- Subject：公共接口
- RealSubject：真实对象
- Proxy：持有 RealSubject 引用，控制访问
- Client：面向 Subject 编程

## 本组三题

- **12-1 成本查询的权限代理**（基础，30 分钟）：`CostService` 接口：`BigDecimal queryCost(String item)`、`BigDecimal queryMargin(String item)`。
- **12-2 JDK 动态代理统一日志与耗时**（进阶，55 分钟）：`ServiceInvocationHandler implements InvocationHandler`：记录方法名、参数、耗时；超过 200ms 打印 `[SLOW]`；异常时打印并原样抛出。
- **12-3 大报表的虚拟代理与缓存代理**（综合，65 分钟）：`BigReport` 接口：`List<String[]> rows(int offset, int limit)`、`int totalRows()`、`byte[] exportAll()`。

## 学习建议

1. 第一题静态代理手写清楚；第二题用 JDK 动态代理一次搞定所有 Service；第三题把虚拟代理（懒加载）和缓存代理叠起来，这是报表场景的真实需求。
