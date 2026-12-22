# 10-1 下单门面

| 项目 | 内容 |
| --- | --- |
| 题号 | 10-1 |
| 设计模式 | 外观模式（Facade） |
| 难度 | 基础 |
| 建议用时 | 35 分钟 |
| 运行环境 | JDK 8，无数据库、无第三方依赖 |

## 1. 业务背景

下单要协调 5 个子系统：商品中心（查价）、库存（锁库存）、促销（算优惠）、订单（落单）、消息（通知）。Controller 里现在是 200 行，改一处促销规则要重新理一遍整个流程。

## 2. 功能需求

1. `OrderFacade.placeOrder(PlaceOrderCommand cmd)` 返回 `PlaceOrderResult`。
2. 子系统（模拟）：`ProductService.priceOf(item)`、`StockService.lock(item, wh, qty)/release(...)`、`PromotionService.discount(amount, couponCode)`、`OrderRepository.save(order)`。
3. 门面负责顺序与补偿：锁库存失败 → 直接返回失败；落单失败 → 释放已锁库存；成功 → 返回订单号与实付金额。
4. 门面不含业务规则（优惠怎么算在 PromotionService 里），只做编排 + 异常翻译（统一包装成 `PlaceOrderException`）。
5. `Demo`：正常下单、库存不足、优惠券无效三个场景。

## 3. 代码骨架

方法体全部是 `TODO`，需要你自己补全；类名、方法签名可以按需增删，但请不要把模式角色写丢。

| 类型 | 形态 | 职责 |
| --- | --- | --- |
| `PlaceOrderCommand` | 类 | 下单命令 |
| `PlaceOrderResult` | 类 | 下单结果 |
| `PlaceOrderException` | 类 | 下单异常 |
| `ProductService` | 类 | 商品中心（子系统） |
| `StockService` | 类 | 库存中心（子系统） |
| `PromotionService` | 类 | 促销中心（子系统） |
| `OrderRepository` | 类 | 订单存储（子系统） |
| `OrderFacade` | 类 | 下单门面 |
| `Demo` | 类 | 本题的演示入口，验收清单里的场景都在这里跑出来 |

目录结构：

```
01-order-placement-facade/
├── README.md
├── run.sh
└── src/main/java/erp/facade/p1/
    ├── Demo.java
    ├── OrderFacade.java
    ├── OrderRepository.java
    ├── PlaceOrderCommand.java
    ├── PlaceOrderException.java
    ├── PlaceOrderResult.java
    ├── ProductService.java
    ├── PromotionService.java
    └── StockService.java
```

## 4. 数据与运行

本题不依赖外部文件，样例数据直接写死在 Java 源码里（见 `Demo` 或常量类）。

```bash
# 先进入本题目录（就是 README 所在的这一层）
./run.sh
```

运行后按 `Demo` 里打印的顺序核对结果；建议在 `Demo` 里至少覆盖正常流程 + 1 个异常分支。

## 5. 验收清单

- [ ] 正常下单返回订单号，且库存被扣减
- [ ] 库存不足时返回失败，且没有生成订单
- [ ] 落单失败时库存被释放（Demo 里打印前后库存对比）
- [ ] Controller 侧（Demo）只调 `facade.placeOrder`，不 import 任何子系统类
- [ ] 子系统异常被翻译成 `PlaceOrderException`，消息里能看到原始原因

## 6. 设计提示

- 外观不是'再加一层'，而是'把编排从 Controller 挪到一个有名字的类里'。
- 补偿逻辑用 try/catch/finally 或显式状态标志，别写在一堆 if 里。

## 7. 常见错误（自查）

- 门面里写了具体优惠算法，子系统变成空壳。
- 落单失败没释放库存，第二天库存对不上（这类问题最难查）。

## 8. 加分项

- 给门面加 `preview(cmd)`：只算价不锁库存，供前端试算。

## 9. 提交与评审

完成后把 `src` 目录（或整个题目文件夹）发给我，我会按下面 5 个维度评分并给出改进建议：

| 维度 | 权重 | 关注点 |
| --- | --- | --- |
| 模式落地准确性 | 30 | 角色是否齐备、职责是否与 GoF 意图一致、有没有"为了用而用" |
| 职责划分 | 20 | 类间耦合、单一职责、依赖倒置 |
| 扩展性 | 20 | 新增一种实现/规则时是否需要改动已有代码（开闭原则） |
| 边界与健壮性 | 15 | 空值、并发、异常、非法输入 |
| 代码风格 | 15 | 命名、常量、Javadoc、日志 |
