# 21-1 客户等级折扣策略

| 项目 | 内容 |
| --- | --- |
| 题号 | 21-1 |
| 设计模式 | 策略模式（Strategy） |
| 难度 | 基础 |
| 建议用时 | 30 分钟 |
| 运行环境 | JDK 8，无数据库、无第三方依赖 |

## 1. 业务背景

客户分普通/银卡/金卡/黑卡，折扣 100/98/95/90，大促期间所有等级额外 95 折。折扣算法经常调整，产品经理每次都要找开发改代码。

## 2. 功能需求

1. `DiscountStrategy` 接口：`BigDecimal apply(BigDecimal amount)`、`String name()`。
2. 三个实现：`SilverStrategy`(98 折)、`GoldStrategy`(95 折)、`BlackStrategy`(90 折)；普通客户不参与折扣时可用 `NoDiscountStrategy`（你决定要不要加）。
3. `StrategySelector`：按客户等级返回策略（`Map<String, DiscountStrategy>`，未知等级抛异常或返回原价策略，注释说明）。
4. `PriceEngine`：持有策略，`setStrategy` 运行期切换，`BigDecimal checkout(BigDecimal amount)`。
5. 大促：用 `PromotionStrategy` 包装（再乘 0.95），说明这是装饰还是策略组合。
6. `Demo`：4 个等级 × 平时/大促 = 8 个金额，打印对照表。

## 3. 代码骨架

方法体全部是 `TODO`，需要你自己补全；类名、方法签名可以按需增删，但请不要把模式角色写丢。

| 类型 | 形态 | 职责 |
| --- | --- | --- |
| `DiscountStrategy` | 接口 | 折扣策略 |
| `SilverStrategy` | 类 | 银卡 98 折 |
| `GoldStrategy` | 类 | 金卡 95 折 |
| `BlackStrategy` | 类 | 黑卡 90 折 |
| `PromotionStrategy` | 类 | 大促叠加（再 95 折） |
| `StrategySelector` | 类 | 策略选择器 |
| `PriceEngine` | 类 | 计价引擎（Context） |
| `Demo` | 类 | 本题的演示入口，验收清单里的场景都在这里跑出来 |

目录结构：

```
01-customer-tier-discount-strategy/
├── README.md
├── run.sh
└── src/main/java/erp/strategy/p1/
    ├── BlackStrategy.java
    ├── Demo.java
    ├── DiscountStrategy.java
    ├── GoldStrategy.java
    ├── PriceEngine.java
    ├── PromotionStrategy.java
    ├── SilverStrategy.java
    └── StrategySelector.java
```

## 4. 数据与运行

本题不依赖外部文件，样例数据直接写死在 Java 源码里（见 `Demo` 或常量类）。

```bash
# 先进入本题目录（就是 README 所在的这一层）
./run.sh
```

运行后按 `Demo` 里打印的顺序核对结果；建议在 `Demo` 里至少覆盖正常流程 + 1 个异常分支。

## 5. 验收清单

- [ ] V1 1000 元 → 980.00，V3 → 900.00
- [ ] 大促下 V3 1000 元 → 855.00
- [ ] 未知等级抛异常且消息列出支持等级
- [ ] `PriceEngine.setStrategy` 后结果立即变化
- [ ] 金额一律 2 位小数、`HALF_UP`

## 6. 设计提示

- 策略与装饰的区别：策略是'换一种算法'，装饰是'在原算法上叠加'。本题的 `PromotionStrategy` 用的是装饰手法，要在 README 里说清你为什么这么做。
- `StrategySelector` 里用 Map 而不是 if-else，新增等级不用改代码。

## 7. 常见错误（自查）

- `apply` 里直接改传入的 BigDecimal（BigDecimal 不可变，改不了，但逻辑容易写成 `amount.setScale` 忽略返回值）。
- 把等级判断写在 `PriceEngine` 里，策略模式白做。

## 8. 加分项

- 支持'阶梯折扣'：满 1000 打 95 折，满 5000 打 9 折。

## 9. 提交与评审

完成后把 `src` 目录（或整个题目文件夹）发给我，我会按下面 5 个维度评分并给出改进建议：

| 维度 | 权重 | 关注点 |
| --- | --- | --- |
| 模式落地准确性 | 30 | 角色是否齐备、职责是否与 GoF 意图一致、有没有"为了用而用" |
| 职责划分 | 20 | 类间耦合、单一职责、依赖倒置 |
| 扩展性 | 20 | 新增一种实现/规则时是否需要改动已有代码（开闭原则） |
| 边界与健壮性 | 15 | 空值、并发、异常、非法输入 |
| 代码风格 | 15 | 命名、常量、Javadoc、日志 |
