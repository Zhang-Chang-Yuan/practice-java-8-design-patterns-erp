# 13-2 订单提交校验链

| 项目 | 内容 |
| --- | --- |
| 题号 | 13-2 |
| 设计模式 | 责任链模式（Chain of Responsibility） |
| 难度 | 进阶 |
| 建议用时 | 50 分钟 |
| 运行环境 | JDK 8，无数据库、无第三方依赖 |

## 1. 业务背景

订单提交前要过 6 道校验：必填字段、数量大于 0、客户信用额度、库存可用、低于底价拦截、黑名单客户。规则经常增删，而且两种模式都要：给用户看要'一次列全部错误'，接口调用要'快速失败'省资源。

## 2. 功能需求

1. `Validator` 接口：`void validate(OrderContext ctx, List<String> errors)`（不抛异常，往 errors 里塞）。
2. `AbstractValidator`：持 next，`validate` 先跑自己的 `doValidate`，再根据 `failFast` 与 `errors.isEmpty()` 决定是否继续。
3. 三个校验器：`RequiredFieldValidator`（客户、物料、仓库非空）、`QtyLimitValidator`（1~9999）、`CreditLimitValidator`（订单金额 + 已用额度 <= 信用额度）。
4. `ValidatorChain`：`add(Validator)` 组装，`ValidationResult validate(ctx, boolean failFast)`。
5. `Demo`：构造一个'客户为空 + 数量 0 + 超额度'的订单，分别用 failFast=true/false 跑，打印错误条数。

## 3. 代码骨架

方法体全部是 `TODO`，需要你自己补全；类名、方法签名可以按需增删，但请不要把模式角色写丢。

| 类型 | 形态 | 职责 |
| --- | --- | --- |
| `OrderContext` | 类 | 待校验订单 |
| `ValidationResult` | 类 | 校验结果 |
| `Validator` | 接口 | 校验器 |
| `AbstractValidator` | 抽象类 | 校验器基类（持 next + failFast） |
| `RequiredFieldValidator` | 类 | 必填校验 |
| `QtyLimitValidator` | 类 | 数量校验 |
| `CreditLimitValidator` | 类 | 信用额度校验 |
| `ValidatorChain` | 类 | 校验链组装器 |
| `Demo` | 类 | 本题的演示入口，验收清单里的场景都在这里跑出来 |

目录结构：

```
02-order-submission-validation-chain/
├── README.md
├── run.sh
└── src/main/java/erp/chain/p2/
    ├── AbstractValidator.java
    ├── CreditLimitValidator.java
    ├── Demo.java
    ├── OrderContext.java
    ├── QtyLimitValidator.java
    ├── RequiredFieldValidator.java
    ├── ValidationResult.java
    ├── Validator.java
    └── ValidatorChain.java
```

## 4. 数据与运行

本题不依赖外部文件，样例数据直接写死在 Java 源码里（见 `Demo` 或常量类）。

```bash
# 先进入本题目录（就是 README 所在的这一层）
./run.sh
```

运行后按 `Demo` 里打印的顺序核对结果；建议在 `Demo` 里至少覆盖正常流程 + 1 个异常分支。

## 5. 验收清单

- [ ] failFast=true 时只返回 1 条错误（必填最先命中）
- [ ] failFast=false 时返回 3 条错误，顺序与链顺序一致
- [ ] 校验器不抛异常，全部通过 errors 返回
- [ ] 新增 `BlacklistValidator` 只加一个类 + 一行 add
- [ ] `ValidationResult.getErrors()` 不可修改

## 6. 设计提示

- 把'是否继续'的判断放在抽象基类，具体校验器只关心自己的规则，这是责任链最清爽的写法。
- `failFast` 要么做成员变量（构造链时决定），要么做方法参数；本题用方法参数，注意线程安全（Demo 单线程没关系，注释说明）。

## 7. 常见错误（自查）

- 具体校验器里 `throw new IllegalArgumentException`，链就断了，错误收集不到。
- `setNext` 后忘了把新节点接到尾部，链断在中间。

## 8. 加分项

- 加 `ErrorCodeEnum`，让前端按 code 做多语言。

## 9. 提交与评审

完成后把 `src` 目录（或整个题目文件夹）发给我，我会按下面 5 个维度评分并给出改进建议：

| 维度 | 权重 | 关注点 |
| --- | --- | --- |
| 模式落地准确性 | 30 | 角色是否齐备、职责是否与 GoF 意图一致、有没有"为了用而用" |
| 职责划分 | 20 | 类间耦合、单一职责、依赖倒置 |
| 扩展性 | 20 | 新增一种实现/规则时是否需要改动已有代码（开闭原则） |
| 边界与健壮性 | 15 | 空值、并发、异常、非法输入 |
| 代码风格 | 15 | 命名、常量、Javadoc、日志 |
