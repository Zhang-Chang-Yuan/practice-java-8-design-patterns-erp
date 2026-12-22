# 04-1 采购订单构建器

| 项目 | 内容 |
| --- | --- |
| 题号 | 04-1 |
| 设计模式 | 建造者模式（Builder） |
| 难度 | 基础 |
| 建议用时 | 35 分钟 |
| 运行环境 | JDK 8，无数据库、无第三方依赖 |

## 1. 业务背景

采购订单字段越来越多（单号、供应商、币种、交货地址、付款条件、明细行、备注、审批人），构造器参数已经 12 个，调用方经常传错位置——把交货地址传成付款条件，货发到了错误的地址。

## 2. 功能需求

1. `PurchaseOrder` 不可变：字段全 `final`、无 setter、构造器包级私有，只提供 getter。
2. `PurchaseOrderBuilder` 链式方法：`orderNo/supplier/currency/addLine/deliveryAddress/paymentTerm/remark/approver`。
3. 默认值：`currency=CNY`、`paymentTerm=NET30`、`deliveryDate=下单日+7 天`。
4. `build()` 校验：单号非空、供应商非空、至少一行明细、数量 > 0、单价 >= 0；失败抛 `IllegalStateException` 并指明字段名。
5. 金额自动汇总（数量 × 单价，`HALF_UP` 保留 2 位），同一个 builder `build()` 两次得到的对象互不影响。

## 3. 代码骨架

方法体全部是 `TODO`，需要你自己补全；类名、方法签名可以按需增删，但请不要把模式角色写丢。

| 类型 | 形态 | 职责 |
| --- | --- | --- |
| `PurchaseOrderLine` | 类 | 采购明细行（不可变） |
| `PurchaseOrder` | 类（final） | 采购订单（不可变产品） |
| `PurchaseOrderBuilder` | 类 | 采购订单构建器 |
| `Demo` | 类 | 本题的演示入口，验收清单里的场景都在这里跑出来 |

目录结构：

```
01-purchase-order-builder/
├── README.md
├── run.sh
└── src/main/java/erp/builder/p1/
    ├── Demo.java
    ├── PurchaseOrder.java
    ├── PurchaseOrderBuilder.java
    └── PurchaseOrderLine.java
```

## 4. 数据与运行

本题不依赖外部文件，样例数据直接写死在 Java 源码里（见 `Demo` 或常量类）。

```bash
# 先进入本题目录（就是 README 所在的这一层）
./run.sh
```

运行后按 `Demo` 里打印的顺序核对结果；建议在 `Demo` 里至少覆盖正常流程 + 1 个异常分支。

## 5. 验收清单

- [ ] 缺供应商时 `build()` 抛异常且消息含 `supplier`
- [ ] 不传 currency 时默认 CNY，不传付款条件时 NET30
- [ ] 三行明细金额汇总正确（含 0.1 + 0.2 这类浮点陷阱数据）
- [ ] 同一 builder `build()` 两次，第二次 `addLine` 不影响第一次的结果
- [ ] `getLines()` 返回的列表不可修改

## 6. 设计提示

- 不可变产品 + 可变 builder 是标准组合；`PurchaseOrder` 构造器用包级可见性，把'只能由 builder 创建'落到实处。
- `BigDecimal` 用字符串构造（`new BigDecimal("12.5")`），不要用 `new BigDecimal(12.5)`。

## 7. 常见错误（自查）

- getter 直接返回内部 `List`，外部一 `add` 就破坏了不可变性。
- `build()` 里不校验，把脏数据留给数据库约束（本题没有数据库，问题会一路带到业务层）。

## 8. 加分项

- 加 `copyBuilder()`：从已有订单生成 builder，实现'改一单再下单'。

## 9. 提交与评审

完成后把 `src` 目录（或整个题目文件夹）发给我，我会按下面 5 个维度评分并给出改进建议：

| 维度 | 权重 | 关注点 |
| --- | --- | --- |
| 模式落地准确性 | 30 | 角色是否齐备、职责是否与 GoF 意图一致、有没有"为了用而用" |
| 职责划分 | 20 | 类间耦合、单一职责、依赖倒置 |
| 扩展性 | 20 | 新增一种实现/规则时是否需要改动已有代码（开闭原则） |
| 边界与健壮性 | 15 | 空值、并发、异常、非法输入 |
| 代码风格 | 15 | 命名、常量、Javadoc、日志 |
