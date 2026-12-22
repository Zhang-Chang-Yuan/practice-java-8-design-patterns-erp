# 02 工厂方法模式（Factory Method）

> 定义创建对象的接口，让子类决定实例化哪个类，把'用哪个实现'的决策从业务代码里挪出去。

## 角色

- Product：产品接口
- ConcreteProduct：具体产品
- Creator：声明工厂方法（返回 Product）
- ConcreteCreator：实现工厂方法，决定具体产品

## 本组三题

- **02-1 报表导出器工厂**（基础，35 分钟）：`Exporter` 接口：`String format()`、`void export(List<String[]> rows, Path target) throws IOException`。
- **02-2 物流承运商对接工厂**（进阶，45 分钟）：`ShippingService` 接口：`String createWaybill(Shipment s)`、`String queryTrace(String waybillNo)`、`void cancel(String waybillNo)`。
- **02-3 入库单解析器工厂（按格式自动识别）**（综合，60 分钟）：`InboundParser` 接口：`String name()`、`boolean supports(String firstLine)`、`InboundDoc parse(Path file) throws IOException`。

## 学习建议

1. 第一题体会'模板流程 + 子类决定产品'；第二题把工厂升级成注册表（新增实现不改工厂）；第三题用产品自身的 `supports()` 做自注册选择，这才是能落地的写法。
