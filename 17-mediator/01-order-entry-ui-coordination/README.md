# 17-1 订单录入界面联动

| 项目 | 内容 |
| --- | --- |
| 题号 | 17-1 |
| 设计模式 | 中介者模式（Mediator） |
| 难度 | 基础 |
| 建议用时 | 35 分钟 |
| 运行环境 | JDK 8，无数据库、无第三方依赖 |

## 1. 业务背景

订单录入页有四个模块：客户、价格、库存、信用额度。选客户会带出价格等级、影响价格、影响库存预占、影响信用额度检查。现在四个模块互相持有引用，改一个要动四个，还经常出现 A 改 B、B 又改 A 的死循环。

## 2. 功能需求

1. `OrderMediator` 接口：`void notify(Colleague sender, String event, Object data)`。
2. `Colleague` 抽象：持有 mediator，`void changed(String event, Object data)` 调 `mediator.notify(this, ...)`。
3. 四个同事：`CustomerPanel`（选客户）、`PricePanel`（按价格等级算价）、`StockPanel`（预占库存）、`CreditPanel`（检查额度）。
4. `OrderFormMediator`：按事件类型分发给相关模块；必须防止循环触发（用 `updating` 标志或事件白名单）。
5. `Demo`：选择客户 → 打印四个模块的联动结果；再改数量 → 只触发价格与库存。
6. 同事类之间不允许互相 import（自查：四个 Panel 里没有 `new XxxPanel`）。

## 3. 代码骨架

方法体全部是 `TODO`，需要你自己补全；类名、方法签名可以按需增删，但请不要把模式角色写丢。

| 类型 | 形态 | 职责 |
| --- | --- | --- |
| `OrderMediator` | 接口 | 中介者接口 |
| `Colleague` | 抽象类 | 同事基类 |
| `CustomerPanel` | 类 | 客户模块 |
| `PricePanel` | 类 | 价格模块 |
| `StockPanel` | 类 | 库存模块 |
| `CreditPanel` | 类 | 信用额度模块 |
| `OrderFormMediator` | 类 | 订单表单中介者（集中协调） |
| `Demo` | 类 | 本题的演示入口，验收清单里的场景都在这里跑出来 |

目录结构：

```
01-order-entry-ui-coordination/
├── README.md
├── run.sh
└── src/main/java/erp/mediator/p1/
    ├── Colleague.java
    ├── CreditPanel.java
    ├── CustomerPanel.java
    ├── Demo.java
    ├── OrderFormMediator.java
    ├── OrderMediator.java
    ├── PricePanel.java
    └── StockPanel.java
```

## 4. 数据与运行

本题不依赖外部文件，样例数据直接写死在 Java 源码里（见 `Demo` 或常量类）。

```bash
# 先进入本题目录（就是 README 所在的这一层）
./run.sh
```

运行后按 `Demo` 里打印的顺序核对结果；建议在 `Demo` 里至少覆盖正常流程 + 1 个异常分支。

## 5. 验收清单

- [ ] 选客户后价格变成 VIP 价、库存预占 10 件、额度检查被执行
- [ ] 任何联动都不会无限循环（打印次数有限）
- [ ] 四个 Panel 之间没有任何直接引用
- [ ] `changeQty(5)` 只触发库存与额度，不重复算价
- [ ] 新增一个 `CouponPanel` 只需改中介者，不动其它 Panel

## 6. 设计提示

- 中介者的价值是'把网状依赖变成星型依赖'：同事只认识中介者，中介者认识所有人。
- 循环触发用 `updating` 布尔量最省事：notify 入口置 true，finally 置 false。

## 7. 常见错误（自查）

- 中介者里直接操作同事的私有状态（应该通过同事的公开方法）。
- 同事里 `new` 另一个同事，网状依赖又回来了。

## 8. 加分项

- 把中介者的分发逻辑做成 `Map<String, List<Consumer>>` 事件表驱动。

## 9. 提交与评审

完成后把 `src` 目录（或整个题目文件夹）发给我，我会按下面 5 个维度评分并给出改进建议：

| 维度 | 权重 | 关注点 |
| --- | --- | --- |
| 模式落地准确性 | 30 | 角色是否齐备、职责是否与 GoF 意图一致、有没有"为了用而用" |
| 职责划分 | 20 | 类间耦合、单一职责、依赖倒置 |
| 扩展性 | 20 | 新增一种实现/规则时是否需要改动已有代码（开闭原则） |
| 边界与健壮性 | 15 | 空值、并发、异常、非法输入 |
| 代码风格 | 15 | 命名、常量、Javadoc、日志 |
