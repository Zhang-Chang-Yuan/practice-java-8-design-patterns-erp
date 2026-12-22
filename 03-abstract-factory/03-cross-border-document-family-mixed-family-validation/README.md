# 03-3 跨境单据族与串族校验

| 项目 | 内容 |
| --- | --- |
| 题号 | 03-3 |
| 设计模式 | 抽象工厂模式（Abstract Factory） |
| 难度 | 综合 |
| 建议用时 | 65 分钟 |
| 运行环境 | JDK 8，无数据库、无第三方依赖 |

## 1. 业务背景

跨境订单要按目的国生成一整套单据：商业发票、装箱单、报关单。上个月出过一次事故——发票用的是美国模板、报关单用的是欧盟模板，货到海关被整批退回。复盘结论：三份单据必须来自同一个工厂，并且要能在生成时自检。

## 2. 功能需求

1. 产品接口 `Invoice`、`PackingList`、`CustomsForm`，每个都要有 `String country()` 与 `String render(OrderInfo order)`。
2. `DocumentFactory` 接口：三个创建方法 + `String country()`。给 `CnDocumentFactory`、`UsDocumentFactory` 骨架，`EuDocumentFactory` 由你实现。
3. `DocumentBundle`：构造时接收一个工厂，一次性创建三份单据；`render(OrderInfo)` 输出整套单据；`validateSameCountry()` 校验三份单据的国家标识一致，不一致抛 `IllegalStateException`（模拟串族事故）。
4. `OrderInfo`：订单号、收货人、目的国、金额、币种、`List<String> itemCodes`。
5. `Demo` 正常生成一套中国单据，再手工塞一份美国发票进 bundle，验证校验能拦住。

## 3. 代码骨架

方法体全部是 `TODO`，需要你自己补全；类名、方法签名可以按需增删，但请不要把模式角色写丢。

| 类型 | 形态 | 职责 |
| --- | --- | --- |
| `OrderInfo` | 类 | 跨境订单信息 |
| `Invoice` | 接口 | 商业发票 |
| `PackingList` | 接口 | 装箱单 |
| `CustomsForm` | 接口 | 报关单 |
| `DocumentFactory` | 接口 | 单据族工厂 |
| `CnDocumentFactory` | 类 | 中国单据族 |
| `DocumentBundle` | 类 | 整套单据（保证同族） |
| `Demo` | 类 | 本题的演示入口，验收清单里的场景都在这里跑出来 |

目录结构：

```
03-cross-border-document-family-mixed-family-validation/
├── README.md
├── run.sh
└── src/main/java/erp/abstractfactory/p3/
    ├── CnDocumentFactory.java
    ├── CustomsForm.java
    ├── Demo.java
    ├── DocumentBundle.java
    ├── DocumentFactory.java
    ├── Invoice.java
    ├── OrderInfo.java
    └── PackingList.java
```

## 4. 数据与运行

本题不依赖外部文件，样例数据直接写死在 Java 源码里（见 `Demo` 或常量类）。

```bash
# 先进入本题目录（就是 README 所在的这一层）
./run.sh
```

运行后按 `Demo` 里打印的顺序核对结果；建议在 `Demo` 里至少覆盖正常流程 + 1 个异常分支。

## 5. 验收清单

- [ ] `new DocumentBundle(new CnDocumentFactory())` 三份单据都是 CN
- [ ] `replaceInvoice(new UsInvoice())` 后 `render` 抛异常且消息里能看到 CN/US 混用
- [ ] 新增 `EuDocumentFactory` 时 `DocumentBundle` 零改动
- [ ] 三份单据的渲染都带国家前缀，便于肉眼核对

## 6. 设计提示

- 一致性校验是抽象工厂的'附加价值'：族信息要能被产品反查，所以每个产品都要有 `country()`。
- `replaceInvoice` 故意留一个后门方法，是为了让你能在 Demo 里复现事故，而不是让生产代码随便换单据。

## 7. 常见错误（自查）

- `DocumentBundle` 内部 `new CnInvoice()`，工厂就形同虚设。
- 校验只比较 `getClass().getName().contains("Cn")`，改个类名就失效。

## 8. 加分项

- 把 `country()` 抽成 `LocalizedDocument` 基接口，让三个单据接口继承它。

## 9. 提交与评审

完成后把 `src` 目录（或整个题目文件夹）发给我，我会按下面 5 个维度评分并给出改进建议：

| 维度 | 权重 | 关注点 |
| --- | --- | --- |
| 模式落地准确性 | 30 | 角色是否齐备、职责是否与 GoF 意图一致、有没有"为了用而用" |
| 职责划分 | 20 | 类间耦合、单一职责、依赖倒置 |
| 扩展性 | 20 | 新增一种实现/规则时是否需要改动已有代码（开闭原则） |
| 边界与健壮性 | 15 | 空值、并发、异常、非法输入 |
| 代码风格 | 15 | 命名、常量、Javadoc、日志 |
