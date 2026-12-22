# 19 观察者模式（Observer）

> 定义对象间的一对多依赖，当一个对象状态改变时，所有依赖它的对象都得到通知并自动更新。

## 角色

- Subject：维护观察者列表，状态变化时通知
- Observer：更新接口
- ConcreteSubject / ConcreteObserver：具体实现

## 本组三题

- **19-1 订单状态变更通知**（基础，30 分钟）：`OrderObserver` 接口：`void onStatusChanged(OrderEvent e)`、`String name()`。
- **19-2 安全库存告警与三级升级**（进阶，55 分钟）：`StockObserver` 接口：`int priority()`、`long delayMillis()`、`boolean supports(StockAlert a)`、`void onLowStock(StockAlert a)`。
- **19-3 事件总线（异步 + 异常隔离 + 取消订阅）**（综合，70 分钟）：`EventListener` 接口：`void onEvent(Object event)`、`String name()`。

## 学习建议

1. 第一题是标准一对多；第二题要注意'观察者的优先级与升级策略'；第三题是事件总线，重点在异常隔离与异步，别让一个监听器拖垮全流程。
