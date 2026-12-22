# 21-2 库存分配策略（FIFO/效期/就近）

| 项目 | 内容 |
| --- | --- |
| 题号 | 21-2 |
| 设计模式 | 策略模式（Strategy） |
| 难度 | 进阶 |
| 建议用时 | 55 分钟 |
| 运行环境 | JDK 8，无数据库、无第三方依赖 |

## 1. 业务背景

出库时要从多个库存批次里分配：食品类要先进先出、药品类要效期优先、多仓场景要就近仓优先。不同物料用不同策略，策略还要能按仓库覆盖默认配置。

## 2. 功能需求

1. `AllocationStrategy` 接口：`List<Allocation> allocate(List<StockBatch> batches, int qty)`、`String name()`。
2. `StockBatch`：物料、仓库、批次号、数量、入库日、效期、距离（km）。
3. `Allocation`：批次号 + 分配数量。
4. 三个策略：`FifoStrategy`（按入库日升序）、`ExpiryFirstStrategy`（按效期升序）、`NearestStrategy`（按距离升序）。
5. `AllocationService`：按物料编码 + 仓库选策略（Map 配置，默认 FIFO），库存不足抛 `IllegalStateException`（消息含需求与可用总量）。
6. `Demo`：同一批 5 个批次、需求 120，三种策略结果不同。

## 3. 代码骨架

方法体全部是 `TODO`，需要你自己补全；类名、方法签名可以按需增删，但请不要把模式角色写丢。

| 类型 | 形态 | 职责 |
| --- | --- | --- |
| `StockBatch` | 类 | 库存批次 |
| `Allocation` | 类 | 分配结果 |
| `AllocationStrategy` | 接口 | 分配策略 |
| `FifoStrategy` | 类 | 先进先出 |
| `ExpiryFirstStrategy` | 类 | 效期优先 |
| `NearestStrategy` | 类 | 就近仓优先 |
| `AllocationService` | 类 | 分配服务（Context） |
| `Demo` | 类 | 本题的演示入口，验收清单里的场景都在这里跑出来 |

目录结构：

```
02-inventory-allocation-strategy-fifo-expiry-nearest/
├── README.md
├── run.sh
└── src/main/java/erp/strategy/p2/
    ├── Allocation.java
    ├── AllocationService.java
    ├── AllocationStrategy.java
    ├── Demo.java
    ├── ExpiryFirstStrategy.java
    ├── FifoStrategy.java
    ├── NearestStrategy.java
    └── StockBatch.java
```

## 4. 数据与运行

本题不依赖外部文件，样例数据直接写死在 Java 源码里（见 `Demo` 或常量类）。

```bash
# 先进入本题目录（就是 README 所在的这一层）
./run.sh
```

运行后按 `Demo` 里打印的顺序核对结果；建议在 `Demo` 里至少覆盖正常流程 + 1 个异常分支。

## 5. 验收清单

- [ ] 需求 120 时三种策略选出的批次组合不同
- [ ] 库存不足（需求 200）抛异常，消息含需求与可用总量
- [ ] 过期批次被跳过且打印警告
- [ ] `bindItem` 后该物料走指定策略，其它物料仍是 FIFO
- [ ] 分配给同一批次的总量不超过它的库存

## 6. 设计提示

- 贪心分配的标准写法：排序 → 逐个取 `min(remain, batch.qty)` → 更新 remain → 提前退出。
- 策略只管'怎么排序、怎么切分'，库存够不够由 Service 判断，职责不要混。

## 7. 常见错误（自查）

- 排序后直接改原 List（`batches.sort(...)`），影响调用方。
- 分配结果里出现 qty=0 的批次，下游生成空出库行。

## 8. 加分项

- 加 `MinSplitStrategy`：优先从单一批次满足，减少拆分行数。

## 9. 提交与评审

完成后把 `src` 目录（或整个题目文件夹）发给我，我会按下面 5 个维度评分并给出改进建议：

| 维度 | 权重 | 关注点 |
| --- | --- | --- |
| 模式落地准确性 | 30 | 角色是否齐备、职责是否与 GoF 意图一致、有没有"为了用而用" |
| 职责划分 | 20 | 类间耦合、单一职责、依赖倒置 |
| 扩展性 | 20 | 新增一种实现/规则时是否需要改动已有代码（开闭原则） |
| 边界与健壮性 | 15 | 空值、并发、异常、非法输入 |
| 代码风格 | 15 | 命名、常量、Javadoc、日志 |
