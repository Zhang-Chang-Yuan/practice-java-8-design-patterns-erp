# 20 状态模式（State）

> 允许一个对象在其内部状态改变时改变它的行为；把每个状态的行为封装到独立类里，消除庞大的 if/switch。

## 角色

- Context：持有当前状态，把行为委托给状态对象
- State：状态接口（每个状态允许的操作不同）
- ConcreteState：具体状态及其转换

## 本组三题

- **20-1 订单状态机**（基础，35 分钟）：`OrderState` 接口：`pay/ship/cancel/complete`（不允许的操作抛 `IllegalStateException`）、`String name()`、`Set<String> allowedActions()`。
- **20-2 采购申请审批状态与可编辑字段**（进阶，55 分钟）：`PrApplyState` 接口：`submit/approve/reject/close`、`edit(PurchaseApply, field, value)`、`String name()`、`Set<String> editableFields()`。
- **20-3 表驱动状态机 + 动作策略**（综合，75 分钟）：`data/order-fsm.csv` 定义转换表：`from,event,to,guard,action`（guard/action 可为空）。

## 学习建议

1. 第一题把'每个状态能做什么'写清楚；第二题加上'可编辑字段'这类非动作约束；第三题是表驱动 + 策略，最接近真实工作流引擎。
