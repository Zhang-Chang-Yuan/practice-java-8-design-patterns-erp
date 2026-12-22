# 17 中介者模式（Mediator）

> 用一个中介对象封装一系列对象的交互，使各对象不需要显式地相互引用，从而降低耦合、集中控制交互逻辑。

## 角色

- Mediator：定义同事之间通信的接口
- ConcreteMediator：知道所有同事，负责协调
- Colleague：持有 mediator，状态变化时通知它

## 本组三题

- **17-1 订单录入界面联动**（基础，35 分钟）：`OrderMediator` 接口：`void notify(Colleague sender, String event, Object data)`。
- **17-2 出货流程协调者（WMS/MES/财务）**（进阶，55 分钟）：`ShipmentMediator` 接口：`ShipmentResult ship(ShipmentOrder order)`，内部协调三个系统。
- **17-3 审批会签/或签中介者（含超时）**（综合，65 分钟）：`ApprovalMediator` 接口：`void receive(Participant p, boolean approve, String comment)`、`String state()`、`List<String> trail()`。

## 学习建议

1. 第一题是界面联动（最典型）；第二题是跨系统编排，注意'中介者知道流程、同事不知道'；第三题把会签/或签/超时集中到中介者，体会'交互逻辑集中'的好处与代价。
