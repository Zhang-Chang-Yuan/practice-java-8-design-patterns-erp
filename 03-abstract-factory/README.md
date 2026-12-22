# 03 抽象工厂模式（Abstract Factory）

> 提供一个创建'一系列相关或相互依赖对象'的接口，保证同一族产品配套使用，不会串族。

## 角色

- AbstractFactory：声明一族产品的创建方法
- ConcreteFactory：实现某一族产品
- AbstractProduct / ConcreteProduct：产品族
- Client：只依赖抽象工厂与抽象产品

## 本组三题

- **03-1 报表套件工厂（Excel 族 / PDF 族）**（基础，35 分钟）：产品接口：`Table`（`void render(String[][] data)`）、`Chart`（`void draw(String title, int[] series)`）、`Style`（`String font()`、`String border()`）。
- **03-2 多会计准则凭证族**（进阶，55 分钟）：产品接口：`Voucher`（`addEntry(account, debit, credit)`、`isBalanced()`、`String render()`）、`AccountChart`（`boolean exists(String code)`、`String nameOf(String code)`）、`BalanceReport`（`String render(List<Voucher> vouchers)`）。
- **03-3 跨境单据族与串族校验**（综合，65 分钟）：产品接口 `Invoice`、`PackingList`、`CustomsForm`，每个都要有 `String country()` 与 `String render(OrderInfo order)`。

## 学习建议

1. 第一题理解'族'的概念；第二题体会'换一族 = 换一个工厂，业务代码零改动'；第三题才是抽象工厂真正的价值——用一致性校验防止串族事故。
