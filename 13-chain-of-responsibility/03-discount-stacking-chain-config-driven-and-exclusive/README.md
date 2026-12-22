# 13-3 折扣叠加链（配置驱动 + 互斥）

| 项目 | 内容 |
| --- | --- |
| 题号 | 13-3 |
| 设计模式 | 责任链模式（Chain of Responsibility） |
| 难度 | 综合 |
| 建议用时 | 65 分钟 |
| 运行环境 | JDK 8，无数据库、无第三方依赖 |

## 1. 业务背景

促销折扣有多条规则：会员折扣、满减、品类折扣、优惠券。有优先级、有互斥（优惠券与品类折扣不能同享）、有上限（总折扣不超过 30%）。规则顺序从配置读，运营改配置不改代码。

## 2. 功能需求

1. `DiscountHandler` 抽象：`handle(DiscountContext ctx)`，内部决定是否继续（`ctx.stop()`）。
2. `DiscountContext`：原价、当前价、已应用规则列表、是否终止、总折扣上限。
3. 四个 handler：`MemberHandler`（会员 95 折）、`FullCutHandler`（满 1000 减 100）、`CategoryHandler`（家电类 9 折）、`CouponHandler`（券 50 元；发现品类折扣已用则跳过并记录）。
4. `DiscountChainFactory`：从 `data/discount-rules.csv` 读规则顺序，动态组装链（未知规则名抛异常）。
5. `Demo`：两种配置顺序跑同一个订单，结果不同；并验证总折扣不超过 30%。

## 3. 代码骨架

方法体全部是 `TODO`，需要你自己补全；类名、方法签名可以按需增删，但请不要把模式角色写丢。

| 类型 | 形态 | 职责 |
| --- | --- | --- |
| `DiscountContext` | 类 | 折扣上下文 |
| `DiscountHandler` | 抽象类 | 折扣处理器 |
| `MemberHandler` | 类 | 会员折扣 |
| `FullCutHandler` | 类 | 满减 |
| `CategoryHandler` | 类 | 品类折扣 |
| `CouponHandler` | 类 | 优惠券（与品类折扣互斥） |
| `DiscountChainFactory` | 类 | 按配置组装链 |
| `Demo` | 类 | 本题的演示入口，验收清单里的场景都在这里跑出来 |

目录结构：

```
03-discount-stacking-chain-config-driven-and-exclusive/
├── README.md
├── data/
│   └── discount-rules.csv
├── run.sh
└── src/main/java/erp/chain/p3/
    ├── CategoryHandler.java
    ├── CouponHandler.java
    ├── Demo.java
    ├── DiscountChainFactory.java
    ├── DiscountContext.java
    ├── DiscountHandler.java
    ├── FullCutHandler.java
    └── MemberHandler.java
```

## 4. 数据与运行

本题数据放在 `data/` 下，用文件读写实现（不涉及数据库）：

- `data/discount-rules.csv`：题目自带样例数据，读取时用相对路径即可（`run.sh` 已 `cd` 到题目目录）。

```bash
# 先进入本题目录（就是 README 所在的这一层）
./run.sh
```

运行后按 `Demo` 里打印的顺序核对结果；建议在 `Demo` 里至少覆盖正常流程 + 1 个异常分支。

## 5. 验收清单

- [ ] PROMO_A 下优惠券被跳过（因为品类折扣先应用），PROMO_B 下优惠券生效
- [ ] 两种配置最终金额不同，Demo 打印对比
- [ ] 总折扣超过 30% 时被截断到 30%，并记录'已触顶'
- [ ] 配置里写 `UNKNOWN_RULE` 抛 IllegalArgumentException 且消息含规则名
- [ ] `ctx.applied` 能看出实际生效的规则顺序

## 6. 设计提示

- 责任链的'顺序即业务'在本题目体现得最明显：谁在前谁先落地。
- 互斥判断放在 handler 里读 `ctx.hasApplied(...)`，比在工厂里做静态检查更灵活。

## 7. 常见错误（自查）

- `apply` 里直接 `current = current.subtract(x)` 但不校验负数，最后算出负价。
- 总折扣上限按'单条规则'校验，而不是按累计折扣校验。

## 8. 加分项

- 加 `MaxDiscountHandler` 放在链尾统一截断，体会'关注点分离'。

## 9. 提交与评审

完成后把 `src` 目录（或整个题目文件夹）发给我，我会按下面 5 个维度评分并给出改进建议：

| 维度 | 权重 | 关注点 |
| --- | --- | --- |
| 模式落地准确性 | 30 | 角色是否齐备、职责是否与 GoF 意图一致、有没有"为了用而用" |
| 职责划分 | 20 | 类间耦合、单一职责、依赖倒置 |
| 扩展性 | 20 | 新增一种实现/规则时是否需要改动已有代码（开闭原则） |
| 边界与健壮性 | 15 | 空值、并发、异常、非法输入 |
| 代码风格 | 15 | 命名、常量、Javadoc、日志 |
