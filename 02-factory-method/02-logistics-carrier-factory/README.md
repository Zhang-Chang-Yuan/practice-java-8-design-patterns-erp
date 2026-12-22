# 02-2 物流承运商对接工厂

| 项目 | 内容 |
| --- | --- |
| 题号 | 02-2 |
| 设计模式 | 工厂方法模式（Factory Method） |
| 难度 | 进阶 |
| 建议用时 | 45 分钟 |
| 运行环境 | JDK 8，无数据库、无第三方依赖 |

## 1. 业务背景

电商发货要对接顺丰、京东、德邦三家。三家接口参数、返回码、取消规则都不一样，业务代码里到处是 `if (carrier == SF)`。现在要求按承运商编码拿到统一服务，并且新签一家承运商时只加一个类 + 一行注册。

## 2. 功能需求

1. `ShippingService` 接口：`String createWaybill(Shipment s)`、`String queryTrace(String waybillNo)`、`void cancel(String waybillNo)`。
2. 给 `SfShippingService`、`JdShippingService` 两个实现骨架（返回 `SF-<单号>` / `JD-<单号>` 这类可识别字符串即可，不用真调 API）。
3. `ShippingServiceFactory.create(String carrierCode)` 返回实现；未知编码抛 `IllegalArgumentException` 并列出支持的编码。
4. 提供 `register(String code, Supplier<ShippingService>)` 让新承运商自注册；工厂内部用 `Map`，不允许 `switch`。
5. `Demo` 读取 `data/shipments.csv`，按每行的 carrier 列生成面单号并打印，遇到 `YTO` 这种未注册编码要捕获异常继续跑。

## 3. 代码骨架

方法体全部是 `TODO`，需要你自己补全；类名、方法签名可以按需增删，但请不要把模式角色写丢。

| 类型 | 形态 | 职责 |
| --- | --- | --- |
| `Shipment` | 类 | 运单数据（不可变） |
| `ShippingService` | 接口 | 统一承运商服务 |
| `SfShippingService` | 类 | 顺丰实现（模拟） |
| `JdShippingService` | 类 | 京东实现（模拟） |
| `ShippingServiceFactory` | 类 | 承运商服务工厂（注册表实现） |
| `Demo` | 类 | 本题的演示入口，验收清单里的场景都在这里跑出来 |

目录结构：

```
02-logistics-carrier-factory/
├── README.md
├── data/
│   └── shipments.csv
├── run.sh
└── src/main/java/erp/factorymethod/p2/
    ├── Demo.java
    ├── JdShippingService.java
    ├── SfShippingService.java
    ├── Shipment.java
    ├── ShippingService.java
    └── ShippingServiceFactory.java
```

## 4. 数据与运行

本题数据放在 `data/` 下，用文件读写实现（不涉及数据库）：

- `data/shipments.csv`：题目自带样例数据，读取时用相对路径即可（`run.sh` 已 `cd` 到题目目录）。

```bash
# 先进入本题目录（就是 README 所在的这一层）
./run.sh
```

运行后按 `Demo` 里打印的顺序核对结果；建议在 `Demo` 里至少覆盖正常流程 + 1 个异常分支。

## 5. 验收清单

- [ ] 三家编码只有两家实现，第三条 `YTO` 抛异常但 Demo 不中断
- [ ] `register("DBL", DepponShippingService::new)` 后 `create("DBL")` 可用，且工厂代码未改
- [ ] 同一编码 `create` 两次返回不同实例（每次 new），并在注释里说明'服务本身无状态，可以这样'
- [ ] 重量超限时顺丰实现抛的业务异常信息包含单号

## 6. 设计提示

- `Supplier<ShippingService>` 让工厂不依赖具体类，注册方自己提供构造方式，工厂彻底闭包。
- 用 `LinkedHashMap` 可以让 `supported()` 的返回顺序稳定，Demo 输出可复现。

## 7. 常见错误（自查）

- 把承运商编码硬编码在 `if/else` 里，第二题就白做了。
- `create` 里返回单例实例，导致有状态实现（带缓存）互相污染。

## 8. 加分项

- 加一个 `FallbackShippingService`：主承运商失败时自动降级到备选。

## 9. 提交与评审

完成后把 `src` 目录（或整个题目文件夹）发给我，我会按下面 5 个维度评分并给出改进建议：

| 维度 | 权重 | 关注点 |
| --- | --- | --- |
| 模式落地准确性 | 30 | 角色是否齐备、职责是否与 GoF 意图一致、有没有"为了用而用" |
| 职责划分 | 20 | 类间耦合、单一职责、依赖倒置 |
| 扩展性 | 20 | 新增一种实现/规则时是否需要改动已有代码（开闭原则） |
| 边界与健壮性 | 15 | 空值、并发、异常、非法输入 |
| 代码风格 | 15 | 命名、常量、Javadoc、日志 |
