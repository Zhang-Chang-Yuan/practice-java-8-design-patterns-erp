# 14 命令模式（Command）

> 把请求封装成对象，从而可以参数化客户、排队、记录日志、支持撤销与补偿。

## 角色

- Command：声明 execute/undo
- ConcreteCommand：绑定 Receiver 与参数
- Receiver：真正干活的业务对象
- Invoker：触发命令、管理队列与历史

## 本组三题

- **14-1 库存调整命令与撤销**（基础，30 分钟）：`Command` 接口：`void execute()`、`void undo()`、`String description()`。
- **14-2 批量过账：宏命令与整体回滚**（进阶，55 分钟）：`Command` 接口（同题一）+ `MacroCommand`：组合多个命令，execute 顺序执行、undo **逆序**执行。
- **14-3 跨系统 Saga 补偿与断点续跑**（综合，75 分钟）：`CompensableCommand` 接口：`String id()`、`void execute()`、`void compensate()`。

## 学习建议

1. 第一题把 execute/undo 写对；第二题是宏命令 + 批量回滚；第三题是分布式场景的 Saga 补偿，注意'补偿不是 undo'——补偿是业务冲销，要考虑幂等。
