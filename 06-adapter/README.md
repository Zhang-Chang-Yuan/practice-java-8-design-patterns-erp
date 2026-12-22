# 06 适配器模式（Adapter）

> 把一个类的接口转换成客户期望的另一个接口，让原本因接口不兼容而无法协作的类能一起工作。ERP 里几乎全是'对接第三方'的场景。

## 角色

- Target：业务层期望的接口
- Adaptee：已存在但不兼容的类（通常是第三方 SDK，不能改）
- Adapter：实现 Target，内部调用 Adaptee
- Client：只依赖 Target

## 本组三题

- **06-1 老旧库存接口适配**（基础，30 分钟）：目标接口 `StockService`：`boolean deduct(String item, BigDecimal qty, String wh)`、`BigDecimal available(String item, String wh)`。
- **06-2 银企直连双适配**（进阶，55 分钟）：`PaymentGateway` 接口：`PaymentResult pay(PaymentRequest req)`、`PaymentResult query(String tradeNo)`。
- **06-3 税控盘适配：对象适配器 vs 类适配器**（综合，60 分钟）：目标接口 `InvoiceDevice`：`String print(InvoiceData data)`、`void cancel(String invoiceNo, String reason)`、`int remain()`。

## 学习建议

1. 第一题做对象适配器，注意'语义翻译'（结果码→布尔、异常→业务异常）；第二题是两家银行的报文差异；第三题要你比较对象适配器和类适配器的差别，并做一个反向适配。
