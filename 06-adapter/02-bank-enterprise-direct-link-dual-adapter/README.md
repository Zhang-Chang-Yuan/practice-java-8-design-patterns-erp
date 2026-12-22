# 06-2 银企直连双适配

| 项目 | 内容 |
| --- | --- |
| 题号 | 06-2 |
| 设计模式 | 适配器模式（Adapter） |
| 难度 | 进阶 |
| 建议用时 | 55 分钟 |
| 运行环境 | JDK 8，无数据库、无第三方依赖 |

## 1. 业务背景

财务要对接工行、建行两家银企直连。工行要求 XML 报文 + MD5 签名，返回 XML；建行要求 `key=value&...` 串 + RSA 签名，返回 JSON-ish 串。两家返回码语义还不一样（工行 `0000` 成功，建行 `SUCCESS`）。ERP 内部只想看到一个统一的付款结果。

## 2. 功能需求

1. `PaymentGateway` 接口：`PaymentResult pay(PaymentRequest req)`、`PaymentResult query(String tradeNo)`。
2. `PaymentRequest`（订单号、金额、收款账号、摘要）、`PaymentResult`（success、code、message、bankTradeNo，提供静态工厂 `ok/fail`）。
3. `IcbcClient`（模拟）：`String submit(String xml)` 返回 XML 字符串；`CcbClient`（模拟）：`String send(String body, String sign)` 返回 `code=SUCCESS|FAIL;msg=...;tradeNo=...`。
4. 两个适配器负责：组装报文 → 调 SDK → 解析返回 → 统一成 `PaymentResult`；解析失败抛 `PaymentException`。
5. 金额单位要统一（工行按「分」、建行按「元」），适配器必须做换算，并在注释里写明。
6. `Demo` 用同一段业务代码分别跑两家银行，打印统一结果。

## 3. 代码骨架

方法体全部是 `TODO`，需要你自己补全；类名、方法签名可以按需增删，但请不要把模式角色写丢。

| 类型 | 形态 | 职责 |
| --- | --- | --- |
| `PaymentRequest` | 类 | 统一付款请求 |
| `PaymentResult` | 类 | 统一付款结果 |
| `PaymentException` | 类 | 统一支付异常 |
| `PaymentGateway` | 接口 | 统一支付网关 |
| `IcbcClient` | 类 | 工行 SDK（模拟，不能改） |
| `CcbClient` | 类 | 建行 SDK（模拟，不能改） |
| `IcbcAdapter` | 类 | 工行适配器 |
| `CcbAdapter` | 类 | 建行适配器 |
| `Demo` | 类 | 本题的演示入口，验收清单里的场景都在这里跑出来 |

目录结构：

```
02-bank-enterprise-direct-link-dual-adapter/
├── README.md
├── run.sh
└── src/main/java/erp/adapter/p2/
    ├── CcbAdapter.java
    ├── CcbClient.java
    ├── Demo.java
    ├── IcbcAdapter.java
    ├── IcbcClient.java
    ├── PaymentException.java
    ├── PaymentGateway.java
    ├── PaymentRequest.java
    └── PaymentResult.java
```

## 4. 数据与运行

本题不依赖外部文件，样例数据直接写死在 Java 源码里（见 `Demo` 或常量类）。

```bash
# 先进入本题目录（就是 README 所在的这一层）
./run.sh
```

运行后按 `Demo` 里打印的顺序核对结果；建议在 `Demo` 里至少覆盖正常流程 + 1 个异常分支。

## 5. 验收清单

- [ ] 同一段业务代码（只依赖 PaymentGateway）跑两家银行都成功
- [ ] 工行报文里的金额是 100 元 → 10000 分，反解回来一致
- [ ] 建行返回 FAIL 时 `PaymentResult.success` 为 false 且 message 来自银行原文
- [ ] SDK 抛异常时统一包装成 `PaymentException`
- [ ] 两家银行的 `bankTradeNo` 都能拿到

## 6. 设计提示

- 适配器里做三件事：入参翻译、调用、出参翻译。把这三步拆成私有方法，代码会清爽很多。
- 金额换算统一用 `BigDecimal.movePointRight(2).intValueExact()`，比 `*100` 安全。

## 7. 常见错误（自查）

- 把银行返回的原始 code 直接当业务码往上抛，上层还得知道'工行 0000 才是成功'。
- 签名算法在适配器里写死，换银行要改适配器（应该抽成可替换的 Signer）。

## 8. 加分项

- 抽一个 `AbstractBankAdapter` 模板，把'组装-签名-发送-解析'固定下来，子类只填报文格式。

## 9. 提交与评审

完成后把 `src` 目录（或整个题目文件夹）发给我，我会按下面 5 个维度评分并给出改进建议：

| 维度 | 权重 | 关注点 |
| --- | --- | --- |
| 模式落地准确性 | 30 | 角色是否齐备、职责是否与 GoF 意图一致、有没有"为了用而用" |
| 职责划分 | 20 | 类间耦合、单一职责、依赖倒置 |
| 扩展性 | 20 | 新增一种实现/规则时是否需要改动已有代码（开闭原则） |
| 边界与健壮性 | 15 | 空值、并发、异常、非法输入 |
| 代码风格 | 15 | 命名、常量、Javadoc、日志 |
