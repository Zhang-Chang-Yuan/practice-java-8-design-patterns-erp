# 03-2 多会计准则凭证族

| 项目 | 内容 |
| --- | --- |
| 题号 | 03-2 |
| 设计模式 | 抽象工厂模式（Abstract Factory） |
| 难度 | 进阶 |
| 建议用时 | 55 分钟 |
| 运行环境 | JDK 8，无数据库、无第三方依赖 |

## 1. 业务背景

集团总部用中国会计准则，海外子公司用 IFRS。凭证、科目表、资产负债表三样必须同属一套准则，否则科目编码对不上、报表借贷不平。财务共享中心希望'同一套记账代码，换个工厂就跑另一套准则'。

## 2. 功能需求

1. 产品接口：`Voucher`（`addEntry(account, debit, credit)`、`isBalanced()`、`String render()`）、`AccountChart`（`boolean exists(String code)`、`String nameOf(String code)`）、`BalanceReport`（`String render(List<Voucher> vouchers)`）。
2. `AccountingFactory` 接口：三个创建方法 + `String standard()`。
3. `CasAccountingFactory`（科目 1001 库存现金 / 2202 应付账款 / 6001 主营业务收入）、`IfrsAccountingFactory`（Cash / TradePayable / Revenue）。
4. `AccountingService` 通过构造器注入工厂，提供 `String closeMonth(List<Map<String, Object>> transactions)`：记账 → 校验每张凭证借贷平衡 → 出资产负债表。内部禁止 new 具体产品。
5. 借贷不平衡时抛 `IllegalStateException`，消息里带凭证号与差额。
6. `Demo` 用同一份交易数据分别跑两套准则，打印两份资产负债表。

## 3. 代码骨架

方法体全部是 `TODO`，需要你自己补全；类名、方法签名可以按需增删，但请不要把模式角色写丢。

| 类型 | 形态 | 职责 |
| --- | --- | --- |
| `Voucher` | 接口 | 凭证产品 |
| `AccountChart` | 接口 | 科目表产品 |
| `BalanceReport` | 接口 | 资产负债表产品 |
| `AccountingFactory` | 接口 | 会计准则工厂 |
| `CasAccountingFactory` | 类 | 中国会计准则工厂 |
| `IfrsAccountingFactory` | 类 | IFRS 工厂 |
| `AccountingService` | 类 | 记账服务（只依赖抽象工厂） |
| `Demo` | 类 | 本题的演示入口，验收清单里的场景都在这里跑出来 |

目录结构：

```
02-multi-accounting-standard-voucher-family/
├── README.md
├── run.sh
└── src/main/java/erp/abstractfactory/p2/
    ├── AccountChart.java
    ├── AccountingFactory.java
    ├── AccountingService.java
    ├── BalanceReport.java
    ├── CasAccountingFactory.java
    ├── Demo.java
    ├── IfrsAccountingFactory.java
    └── Voucher.java
```

## 4. 数据与运行

本题不依赖外部文件，样例数据直接写死在 Java 源码里（见 `Demo` 或常量类）。

```bash
# 先进入本题目录（就是 README 所在的这一层）
./run.sh
```

运行后按 `Demo` 里打印的顺序核对结果；建议在 `Demo` 里至少覆盖正常流程 + 1 个异常分支。

## 5. 验收清单

- [ ] 两套准则跑同一份交易数据，输出的科目编码与名称完全不同
- [ ] `AccountingService` 内 grep 不到 `new CasVoucher` / `new IfrsVoucher`
- [ ] 构造一张借贷差 100 的凭证会抛异常且消息含差额
- [ ] `Demo` 里 `new AccountingService(new IfrsAccountingFactory())` 一行切换成功

## 6. 设计提示

- `Voucher` 的实现里自己维护 `BigDecimal` 合计，`isBalanced()` 用 `compareTo` 而不是 `equals`（`1.0` 与 `1.00` 的坑）。
- `BalanceReport` 的入参用 `List<Voucher>`，它只依赖产品接口，不需要知道具体准则。

## 7. 常见错误（自查）

- 把科目编码写成 `static final` 常量放在 `AccountingService` 里，准则就串了。
- 金额用 `double`，借贷差 1 分钱永远对不平。

## 8. 加分项

- 加第三族 `USGAAP`，并统计新增代码行数（体会抽象工厂的扩展成本）。

## 9. 提交与评审

完成后把 `src` 目录（或整个题目文件夹）发给我，我会按下面 5 个维度评分并给出改进建议：

| 维度 | 权重 | 关注点 |
| --- | --- | --- |
| 模式落地准确性 | 30 | 角色是否齐备、职责是否与 GoF 意图一致、有没有"为了用而用" |
| 职责划分 | 20 | 类间耦合、单一职责、依赖倒置 |
| 扩展性 | 20 | 新增一种实现/规则时是否需要改动已有代码（开闭原则） |
| 边界与健壮性 | 15 | 空值、并发、异常、非法输入 |
| 代码风格 | 15 | 命名、常量、Javadoc、日志 |
