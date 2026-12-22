# 09-1 成交价计算装饰链

| 项目 | 内容 |
| --- | --- |
| 题号 | 09-1 |
| 设计模式 | 装饰器模式（Decorator） |
| 难度 | 基础 |
| 建议用时 | 35 分钟 |
| 运行环境 | JDK 8，无数据库、无第三方依赖 |

## 1. 业务背景

成交价 = 原价 → 会员折扣 → 促销满减 → 增值税。规则还会变：大促期间要再加一个'整单抹零'。用继承会变成 2×2×2 个子类，用 if 串会越来越长，还没法单独测试某一层。

## 2. 功能需求

1. `PriceCalculator` 接口：`BigDecimal calc(OrderContext ctx)`、`String describe()`。
2. `BasePriceCalculator`：按 `ctx.getLines()` 汇总原价（数量 × 单价）。
3. 三个装饰器：`MemberDiscountDecorator`（V1:95 折、V2:9 折、V3:85 折，用 `Map` 或 if 都行）、`FullCutDecorator`（满 1000 减 100，最多叠加 3 次）、`TaxDecorator`（13% 增值税，`HALF_UP` 保留 2 位）。
4. 装饰器必须调用被装饰对象的 `calc`，并且 `describe()` 要能拼出完整的处理链，如 `原价 -> 会员95折 -> 满减 -> 税`。
5. 装饰器不能修改入参 `ctx`（`Demo` 里前后打印 `ctx` 校验）。

## 3. 代码骨架

方法体全部是 `TODO`，需要你自己补全；类名、方法签名可以按需增删，但请不要把模式角色写丢。

| 类型 | 形态 | 职责 |
| --- | --- | --- |
| `OrderLine` | 类 | 订单行 |
| `OrderContext` | 类 | 计价上下文 |
| `PriceCalculator` | 接口 | 价格计算组件 |
| `BasePriceCalculator` | 类 | 基础实现：原价汇总 |
| `AbstractPriceDecorator` | 抽象类 | 装饰器基类（持有被装饰对象） |
| `MemberDiscountDecorator` | 类 | 会员折扣装饰器 |
| `FullCutDecorator` | 类 | 满减装饰器 |
| `TaxDecorator` | 类 | 税费装饰器 |
| `Demo` | 类 | 本题的演示入口，验收清单里的场景都在这里跑出来 |

目录结构：

```
01-deal-price-calculation-decorator-chain/
├── README.md
├── run.sh
└── src/main/java/erp/decorator/p1/
    ├── AbstractPriceDecorator.java
    ├── BasePriceCalculator.java
    ├── Demo.java
    ├── FullCutDecorator.java
    ├── MemberDiscountDecorator.java
    ├── OrderContext.java
    ├── OrderLine.java
    ├── PriceCalculator.java
    └── TaxDecorator.java
```

## 4. 数据与运行

本题不依赖外部文件，样例数据直接写死在 Java 源码里（见 `Demo` 或常量类）。

```bash
# 先进入本题目录（就是 README 所在的这一层）
./run.sh
```

运行后按 `Demo` 里打印的顺序核对结果；建议在 `Demo` 里至少覆盖正常流程 + 1 个异常分支。

## 5. 验收清单

- [ ] `describe()` 能看出完整链路，且与实际叠加顺序一致
- [ ] 两种叠加顺序（税在内/税在外）得到不同结果，Demo 都要打印
- [ ] 满减最多减 3 次，不会把金额减成负数
- [ ] 装饰前后 `ctx` 的金额不变
- [ ] 单独测试 `MemberDiscountDecorator` 时不需要构造整条链（可以用一个 lambda 版 delegate）

## 6. 设计提示

- 装饰器的构造参数就是'被装饰对象'，链是 `new TaxDecorator(new FullCutDecorator(new MemberDiscountDecorator(base)))`，从里往外读。
- 金额一律 `BigDecimal` + `setScale(2, RoundingMode.HALF_UP)`。

## 7. 常见错误（自查）

- 子类忘了调 `delegate.calc()`，直接把前面的折扣丢了。
- `describe()` 里写死整条链，与实际组合不符。

## 8. 加分项

- 加 `RoundingDecorator`（抹零到元），并讨论它应该放在税的里面还是外面。

## 9. 提交与评审

完成后把 `src` 目录（或整个题目文件夹）发给我，我会按下面 5 个维度评分并给出改进建议：

| 维度 | 权重 | 关注点 |
| --- | --- | --- |
| 模式落地准确性 | 30 | 角色是否齐备、职责是否与 GoF 意图一致、有没有"为了用而用" |
| 职责划分 | 20 | 类间耦合、单一职责、依赖倒置 |
| 扩展性 | 20 | 新增一种实现/规则时是否需要改动已有代码（开闭原则） |
| 边界与健壮性 | 15 | 空值、并发、异常、非法输入 |
| 代码风格 | 15 | 命名、常量、Javadoc、日志 |
