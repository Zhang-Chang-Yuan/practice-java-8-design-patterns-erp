# 10 外观模式（Facade）

> 为子系统中的一组接口提供一个一致的入口，简化调用、收敛依赖，并在入口处统一处理编排、补偿与异常翻译。

## 角色

- Facade：对外统一入口，内部编排多个子系统
- Subsystem：各自独立的业务能力（不感知 Facade）
- Client：只调 Facade

## 本组三题

- **10-1 下单门面**（基础，35 分钟）：`OrderFacade.placeOrder(PlaceOrderCommand cmd)` 返回 `PlaceOrderResult`。
- **10-2 月结门面：编排与反向补偿**（进阶，60 分钟）：`MonthEndFacade.run(String period)` 返回 `CloseResult`（成功步骤列表、失败步骤、补偿结果、总耗时）。
- **10-3 供应商对账门面（多源数据 + 差异单）**（综合，70 分钟）：`ReconciliationFacade.reconcile(String supplierCode, YearMonth period)` 返回 `ReconciliationReport`。

## 学习建议

1. 第一题纯粹是'收敛调用'；第二题加入失败补偿（分布式场景没有数据库事务可用）；第三题是多源数据聚合 + 差异计算，最接近真实的 ERP 集成工作。
