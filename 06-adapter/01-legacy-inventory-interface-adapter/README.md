# 06-1 老旧库存接口适配

| 项目 | 内容 |
| --- | --- |
| 题号 | 06-1 |
| 设计模式 | 适配器模式（Adapter） |
| 难度 | 基础 |
| 建议用时 | 30 分钟 |
| 运行环境 | JDK 8，无数据库、无第三方依赖 |

## 1. 业务背景

公司换了新 WMS，业务层统一用 `StockService.deduct(item, qty, wh)`。但老 ERP 的库存接口是 `LegacyStockApi.updateStock(wh, item, delta)`，返回值是 int 结果码（0 成功 / 1 参数错 / 2 库存不足），还会抛 `LegacyException`。业务层已经写了几百处调用，不想改。

## 2. 功能需求

1. 目标接口 `StockService`：`boolean deduct(String item, BigDecimal qty, String wh)`、`BigDecimal available(String item, String wh)`。
2. 被适配者 `LegacyStockApi`：`int updateStock(String wh, String item, int delta)`、`int queryStock(String wh, String item)`、可能抛 `LegacyException`（运行时异常）。这个类不能改。
3. `LegacyStockAdapter implements StockService`：数量 `BigDecimal` → `int`（有小数就抛 `IllegalArgumentException`），`deduct` 要传负数 delta。
4. 结果码翻译：0 → true；2 → 抛 `StockShortageException`（继承 RuntimeException）；其它 → 抛 `StockDeductException`，消息里带结果码与原始参数。
5. `LegacyException` 不能直接漏给业务层，必须包装成上面的业务异常。

## 3. 代码骨架

方法体全部是 `TODO`，需要你自己补全；类名、方法签名可以按需增删，但请不要把模式角色写丢。

| 类型 | 形态 | 职责 |
| --- | --- | --- |
| `StockService` | 接口 | 业务层期望的库存接口 |
| `LegacyException` | 类 | 老接口抛的异常（不能改） |
| `LegacyStockApi` | 类 | 老库存接口（第三方，不能改） |
| `StockDeductException` | 类 | 扣减失败业务异常 |
| `StockShortageException` | 类 | 库存不足业务异常 |
| `LegacyStockAdapter` | 类 | 适配器（对象适配器） |
| `Demo` | 类 | 本题的演示入口，验收清单里的场景都在这里跑出来 |

目录结构：

```
01-legacy-inventory-interface-adapter/
├── README.md
├── run.sh
└── src/main/java/erp/adapter/p1/
    ├── Demo.java
    ├── LegacyException.java
    ├── LegacyStockAdapter.java
    ├── LegacyStockApi.java
    ├── StockDeductException.java
    ├── StockService.java
    └── StockShortageException.java
```

## 4. 数据与运行

本题不依赖外部文件，样例数据直接写死在 Java 源码里（见 `Demo` 或常量类）。

```bash
# 先进入本题目录（就是 README 所在的这一层）
./run.sh
```

运行后按 `Demo` 里打印的顺序核对结果；建议在 `Demo` 里至少覆盖正常流程 + 1 个异常分支。

## 5. 验收清单

- [ ] `deduct` 数量传 1.5 时抛 IllegalArgumentException，而不是静默取整
- [ ] 库存不足时抛 `StockShortageException`，消息含物料与仓库
- [ ] 老接口抛 `LegacyException` 时业务层看到的是 `StockDeductException`
- [ ] 业务代码里 grep 不到 `LegacyStockApi`（只有适配器引用它）

## 6. 设计提示

- 适配器的核心是'翻译'：参数顺序、单位、结果码、异常，四样都要转。
- `deduct` 语义是'扣减正数'，老接口是'delta'，所以要传 `-qty`，这是最容易漏的一步。

## 7. 常见错误（自查）

- 把 `LegacyStockApi` 的异常直接 `throw e`，业务层被迫依赖老 SDK。
- `intValue()` 直接截断小数，账实不符。

## 8. 加分项

- 加一个 `BatchStockAdapter`，把批量扣减适配成循环调用 + 部分失败汇总。

## 9. 提交与评审

完成后把 `src` 目录（或整个题目文件夹）发给我，我会按下面 5 个维度评分并给出改进建议：

| 维度 | 权重 | 关注点 |
| --- | --- | --- |
| 模式落地准确性 | 30 | 角色是否齐备、职责是否与 GoF 意图一致、有没有"为了用而用" |
| 职责划分 | 20 | 类间耦合、单一职责、依赖倒置 |
| 扩展性 | 20 | 新增一种实现/规则时是否需要改动已有代码（开闭原则） |
| 边界与健壮性 | 15 | 空值、并发、异常、非法输入 |
| 代码风格 | 15 | 命名、常量、Javadoc、日志 |
