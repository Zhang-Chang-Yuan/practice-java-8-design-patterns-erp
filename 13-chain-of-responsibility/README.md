# 13 责任链模式（Chain of Responsibility）

> 把能处理请求的对象连成一条链，请求沿链传递直到被处理；发送者不需要知道谁会处理。

## 角色

- Handler：声明处理接口与 setNext
- ConcreteHandler：处理自己范围内的请求，否则转发
- Client：把处理器串成链并发起请求

## 本组三题

- **13-1 采购申请分级审批**（基础，30 分钟）：`Approver` 抽象：`Approver setNext(Approver)`、`ApprovalResult approve(PurchaseRequest req)`、`String role()`、`BigDecimal limit()`。
- **13-2 订单提交校验链**（进阶，50 分钟）：`Validator` 接口：`void validate(OrderContext ctx, List<String> errors)`（不抛异常，往 errors 里塞）。
- **13-3 折扣叠加链（配置驱动 + 互斥）**（综合，65 分钟）：`DiscountHandler` 抽象：`handle(DiscountContext ctx)`，内部决定是否继续（`ctx.stop()`）。

## 学习建议

1. 第一题是金额分级（经典）；第二题要注意'快速失败 vs 收集全部错误'两种模式；第三题把链的顺序做成配置，体会'顺序即业务'。
