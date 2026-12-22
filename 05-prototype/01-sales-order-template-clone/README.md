# 05-1 销售订单模板克隆

| 项目 | 内容 |
| --- | --- |
| 题号 | 05-1 |
| 设计模式 | 原型模式（Prototype） |
| 难度 | 基础 |
| 建议用时 | 30 分钟 |
| 运行环境 | JDK 8，无数据库、无第三方依赖 |

## 1. 业务背景

销售订单 80% 的字段和上一单一样（客户、收货地址、付款方式、常用 5 个物料）。业务员希望'复制上一单改改数量'。但如果浅拷贝，改新单的明细会把模板的明细也改了，第二天发现模板全乱了。

## 2. 功能需求

1. `OrderLine implements Cloneable`：`clone()` 返回独立副本（字段全是不可变类型时可以直接 `super.clone()`，但要注释说明理由）。
2. `OrderTemplate implements Cloneable`：`clone()` 必须克隆 `List<OrderLine>`（`new ArrayList` + 逐行 clone），并重置 `orderNo`、`orderDate`、`status`。
3. `TemplateRegistry`：`Map<String, OrderTemplate>` 缓存模板，`register(name, template)`、`createFrom(name)` 返回克隆体；name 不存在抛 `IllegalArgumentException`。
4. `Demo`：注册'标准华东订单'模板 → 克隆两单 → 改第二单第一行数量 → 打印模板与两单，证明互不影响。

## 3. 代码骨架

方法体全部是 `TODO`，需要你自己补全；类名、方法签名可以按需增删，但请不要把模式角色写丢。

| 类型 | 形态 | 职责 |
| --- | --- | --- |
| `OrderLine` | 类 | 订单明细行（可克隆） |
| `OrderTemplate` | 类 | 订单模板（可克隆） |
| `TemplateRegistry` | 类 | 模板注册表 |
| `Demo` | 类 | 本题的演示入口，验收清单里的场景都在这里跑出来 |

目录结构：

```
01-sales-order-template-clone/
├── README.md
├── run.sh
└── src/main/java/erp/prototype/p1/
    ├── Demo.java
    ├── OrderLine.java
    ├── OrderTemplate.java
    └── TemplateRegistry.java
```

## 4. 数据与运行

本题不依赖外部文件，样例数据直接写死在 Java 源码里（见 `Demo` 或常量类）。

```bash
# 先进入本题目录（就是 README 所在的这一层）
./run.sh
```

运行后按 `Demo` 里打印的顺序核对结果；建议在 `Demo` 里至少覆盖正常流程 + 1 个异常分支。

## 5. 验收清单

- [ ] 克隆体 `getLines()` 与模板不是同一个 List 实例
- [ ] 改克隆体第一行数量后，模板与另一单的数量不变
- [ ] 克隆体的 `status` 是 DRAFT、`orderNo` 为 null
- [ ] 注册表里放 3 个模板，`names()` 输出稳定

## 6. 设计提示

- `super.clone()` 是浅拷贝：基本类型和不可变引用会复制，集合只复制引用，所以集合必须手动 `new` 再逐个克隆。
- `Cloneable` 只是标记接口，不实现它调用 `clone()` 会抛 `CloneNotSupportedException`。

## 7. 常见错误（自查）

- `clone()` 里返回 `this`（以为对象不可变）。
- 只 `new ArrayList<>(lines)` 而不 clone 每个元素，明细还是共享的。

## 8. 加分项

- 用拷贝构造器（`new OrderTemplate(other)`）替代 `Cloneable`，比较两种写法的可读性。

## 9. 提交与评审

完成后把 `src` 目录（或整个题目文件夹）发给我，我会按下面 5 个维度评分并给出改进建议：

| 维度 | 权重 | 关注点 |
| --- | --- | --- |
| 模式落地准确性 | 30 | 角色是否齐备、职责是否与 GoF 意图一致、有没有"为了用而用" |
| 职责划分 | 20 | 类间耦合、单一职责、依赖倒置 |
| 扩展性 | 20 | 新增一种实现/规则时是否需要改动已有代码（开闭原则） |
| 边界与健壮性 | 15 | 空值、并发、异常、非法输入 |
| 代码风格 | 15 | 命名、常量、Javadoc、日志 |
