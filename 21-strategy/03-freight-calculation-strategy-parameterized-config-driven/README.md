# 21-3 运费计算策略（参数化 + 配置驱动）

| 项目 | 内容 |
| --- | --- |
| 题号 | 21-3 |
| 设计模式 | 策略模式（Strategy） |
| 难度 | 综合 |
| 建议用时 | 70 分钟 |
| 运行环境 | JDK 8，无数据库、无第三方依赖 |

## 1. 业务背景

运费按承运商算法不同：按重量阶梯、按体积重、按固定首重 + 续重。还有包邮规则（满 99 或 VIP 包邮）。不同承运商的阶梯参数由运营在后台配，不能写死。

## 2. 功能需求

1. `FreightStrategy` 接口：`BigDecimal calc(FreightContext ctx)`、`String code()`。
2. 三个实现：`WeightTierStrategy`（阶梯：1kg 内 8 元，每加 1kg +3 元）、`VolumetricStrategy`（体积重 = 长×宽×高/6000，取大者计费）、`BasePlusStrategy`（首重 10 元/1kg，续重 2 元/0.5kg）。三者的参数都从构造器传入。
3. `FreightStrategyRegistry`：从 `data/freight-rules.csv` 读 `carrier,strategyCode,param1,param2`，构造策略实例。
4. `FreightCalculator`：先判包邮（金额 >= 99 或 VIP），再按承运商取策略计算，最后 `setScale(2, HALF_UP)`。
5. `FreightContext`：重量、长宽高、订单金额、是否 VIP。
6. `Demo`：3 种承运商 × 2 个订单（轻小件 / 重大件），打印运费与是否包邮。

## 3. 代码骨架

方法体全部是 `TODO`，需要你自己补全；类名、方法签名可以按需增删，但请不要把模式角色写丢。

| 类型 | 形态 | 职责 |
| --- | --- | --- |
| `FreightContext` | 类 | 运费计算上下文 |
| `FreightStrategy` | 接口 | 运费策略 |
| `WeightTierStrategy` | 类 | 重量阶梯 |
| `VolumetricStrategy` | 类 | 体积重计费 |
| `BasePlusStrategy` | 类 | 首重 + 续重 |
| `FreightStrategyRegistry` | 类 | 策略注册表（读配置） |
| `FreightCalculator` | 类 | 运费计算器（Context） |
| `Demo` | 类 | 本题的演示入口，验收清单里的场景都在这里跑出来 |

目录结构：

```
03-freight-calculation-strategy-parameterized-config-driven/
├── README.md
├── data/
│   └── freight-rules.csv
├── run.sh
└── src/main/java/erp/strategy/p3/
    ├── BasePlusStrategy.java
    ├── Demo.java
    ├── FreightCalculator.java
    ├── FreightContext.java
    ├── FreightStrategy.java
    ├── FreightStrategyRegistry.java
    ├── VolumetricStrategy.java
    └── WeightTierStrategy.java
```

## 4. 数据与运行

本题数据放在 `data/` 下，用文件读写实现（不涉及数据库）：

- `data/freight-rules.csv`：题目自带样例数据，读取时用相对路径即可（`run.sh` 已 `cd` 到题目目录）。

```bash
# 先进入本题目录（就是 README 所在的这一层）
./run.sh
```

运行后按 `Demo` 里打印的顺序核对结果；建议在 `Demo` 里至少覆盖正常流程 + 1 个异常分支。

## 5. 验收清单

- [ ] 轻小件（0.5kg）三种承运商运费不同且计算正确
- [ ] 重大件（30kg，体积 60×50×40）体积重 20kg，按体积重计费
- [ ] 订单满 99 或 VIP 时运费为 0
- [ ] 配置里写未知承运商抛异常
- [ ] 新增承运商只改 CSV（用同一个策略）

## 6. 设计提示

- 参数从配置来，策略类只管算法，这样同一套算法能给多家承运商用不同价格。
- 重量向上取整用 `setScale(0, RoundingMode.UP)`，`Math.ceil` 对 BigDecimal 不友好。

## 7. 常见错误（自查）

- 体积重没和实重取 max，小件被算成大件。
- 包邮判断放在策略里，每个策略都要写一遍。

## 8. 加分项

- 支持'满件包邮'（满 3 件包邮）与'偏远地区加价'。

## 9. 提交与评审

完成后把 `src` 目录（或整个题目文件夹）发给我，我会按下面 5 个维度评分并给出改进建议：

| 维度 | 权重 | 关注点 |
| --- | --- | --- |
| 模式落地准确性 | 30 | 角色是否齐备、职责是否与 GoF 意图一致、有没有"为了用而用" |
| 职责划分 | 20 | 类间耦合、单一职责、依赖倒置 |
| 扩展性 | 20 | 新增一种实现/规则时是否需要改动已有代码（开闭原则） |
| 边界与健壮性 | 15 | 空值、并发、异常、非法输入 |
| 代码风格 | 15 | 命名、常量、Javadoc、日志 |
