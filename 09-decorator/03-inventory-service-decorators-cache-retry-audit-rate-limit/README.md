# 09-3 库存服务装饰：缓存/重试/审计/限流

| 项目 | 内容 |
| --- | --- |
| 题号 | 09-3 |
| 设计模式 | 装饰器模式（Decorator） |
| 难度 | 综合 |
| 建议用时 | 70 分钟 |
| 运行环境 | JDK 8，无数据库、无第三方依赖 |

## 1. 业务背景

库存查询是热点接口，生产环境需要：本地缓存 5 秒、失败重试 3 次、记录审计日志、每秒限流 100 次。开发环境要全关。四个能力互相影响：限流必须在外层（否则重试会放大流量），审计必须在缓存外层（否则缓存命中就不记日志了）。

## 2. 功能需求

1. `StockQueryService` 接口：`int query(String item, String wh)`、`void deduct(String item, String wh, int qty)`。
2. `DbStockService`（阻塞实现）：`query` 里 `Thread.sleep(50)` 模拟慢查询，随机抛 `RuntimeException`（模拟远程抖动，概率可配置）。
3. 四个装饰器：`CacheDecorator`（`ConcurrentHashMap` + 5 秒过期）、`RetryDecorator`（最多 3 次，每次失败打印）、`AuditDecorator`（记录调用人、方法、耗时）、`RateLimitDecorator`（每秒 100 个令牌的简单令牌桶，超限抛 `RateLimitException`）。
4. 装饰器要能任意组合且顺序正确，`Demo` 里给出'生产顺序'与'错误顺序（限流在最内层）'两次对比，打印实际调用底层次数。
5. `deduct` 不能被缓存（写操作要穿透），要在 `CacheDecorator` 里区分读和写。
6. 所有装饰器都要实现同一个接口，业务代码零改动。

## 3. 代码骨架

方法体全部是 `TODO`，需要你自己补全；类名、方法签名可以按需增删，但请不要把模式角色写丢。

| 类型 | 形态 | 职责 |
| --- | --- | --- |
| `StockQueryService` | 接口 | 库存服务组件 |
| `RateLimitException` | 类 | 限流异常 |
| `DbStockService` | 类 | 真实实现（慢 + 可能抖动） |
| `AbstractStockDecorator` | 抽象类 | 装饰器基类 |
| `CacheEntry` | 类 | 缓存项（值 + 过期时间） |
| `CacheDecorator` | 类 | 本地缓存装饰器 |
| `RetryDecorator` | 类 | 重试装饰器 |
| `AuditDecorator` | 类 | 审计装饰器 |
| `RateLimitDecorator` | 类 | 限流装饰器（令牌桶） |
| `Demo` | 类 | 本题的演示入口，验收清单里的场景都在这里跑出来 |

目录结构：

```
03-inventory-service-decorators-cache-retry-audit-rate-limit/
├── README.md
├── run.sh
└── src/main/java/erp/decorator/p3/
    ├── AbstractStockDecorator.java
    ├── AuditDecorator.java
    ├── CacheDecorator.java
    ├── CacheEntry.java
    ├── DbStockService.java
    ├── Demo.java
    ├── RateLimitDecorator.java
    ├── RateLimitException.java
    ├── RetryDecorator.java
    └── StockQueryService.java
```

## 4. 数据与运行

本题不依赖外部文件，样例数据直接写死在 Java 源码里（见 `Demo` 或常量类）。

```bash
# 先进入本题目录（就是 README 所在的这一层）
./run.sh
```

运行后按 `Demo` 里打印的顺序核对结果；建议在 `Demo` 里至少覆盖正常流程 + 1 个异常分支。

## 5. 验收清单

- [ ] 生产顺序（限流→审计→缓存→重试→真实）下，10 次查询只打 1 次数据库
- [ ] 错误顺序（重试在限流外层）下，底层调用次数被放大（Demo 打印对比）
- [ ] 缓存命中时审计日志仍然有记录
- [ ] `deduct` 不走缓存，且扣减后缓存失效
- [ ] 限流窗口每秒重置，超限抛 RateLimitException 而不是让请求排队

## 6. 设计提示

- 装饰器的顺序就是'洋葱模型'，最外层最先拿到请求。写之前先把期望的洋葱画出来。
- 缓存装饰器要区分读写：读缓存、写穿透并失效，这是缓存代理的标准写法。

## 7. 常见错误（自查）

- 把重试放在限流外面，一次用户请求变成 3 次下游调用，限流形同虚设。
- 缓存放最外层，导致审计、限流全部被缓存穿透掉。
- `CacheEntry` 用 `static` 字段，多个实例共享缓存。

## 8. 加分项

- 把 `RetryDecorator` 改成只对幂等读操作重试，写操作靠业务补偿。

## 9. 提交与评审

完成后把 `src` 目录（或整个题目文件夹）发给我，我会按下面 5 个维度评分并给出改进建议：

| 维度 | 权重 | 关注点 |
| --- | --- | --- |
| 模式落地准确性 | 30 | 角色是否齐备、职责是否与 GoF 意图一致、有没有"为了用而用" |
| 职责划分 | 20 | 类间耦合、单一职责、依赖倒置 |
| 扩展性 | 20 | 新增一种实现/规则时是否需要改动已有代码（开闭原则） |
| 边界与健壮性 | 15 | 空值、并发、异常、非法输入 |
| 代码风格 | 15 | 命名、常量、Javadoc、日志 |
