# 12-1 成本查询的权限代理

| 项目 | 内容 |
| --- | --- |
| 题号 | 12-1 |
| 设计模式 | 代理模式（Proxy） |
| 难度 | 基础 |
| 建议用时 | 30 分钟 |
| 运行环境 | JDK 8，无数据库、无第三方依赖 |

## 1. 业务背景

成本查询 `queryCost(item)` 只有成本会计能查；业务员要看毛利必须走审批。现在每个调用点都写 if 判断用户角色，漏一处就是数据泄露，审计直接判定高危。

## 2. 功能需求

1. `CostService` 接口：`BigDecimal queryCost(String item)`、`BigDecimal queryMargin(String item)`。
2. `CostServiceImpl`：从 `data/cost.csv` 读成本与售价，毛利 = (售价-成本)/售价。
3. `UserContext`：`userId`、`roles`（Set）、`marginApproved`（是否已审批）。
4. `CostServiceSecurityProxy implements CostService`：构造时注入真实对象 + 用户；无 `COST_ACCOUNTANT` 角色访问成本抛 `AccessDeniedException`；`queryMargin` 额外要求 `marginApproved`。
5. `Demo`：成本会计、普通业务员、已审批业务员三个用户分别调用，打印结果或拒绝原因。

## 3. 代码骨架

方法体全部是 `TODO`，需要你自己补全；类名、方法签名可以按需增删，但请不要把模式角色写丢。

| 类型 | 形态 | 职责 |
| --- | --- | --- |
| `AccessDeniedException` | 类 | 无权限异常 |
| `CostService` | 接口 | 成本查询接口 |
| `CostServiceImpl` | 类 | 真实实现（读 CSV） |
| `UserContext` | 类 | 当前用户 |
| `CostServiceSecurityProxy` | 类 | 安全代理（静态代理） |
| `Demo` | 类 | 本题的演示入口，验收清单里的场景都在这里跑出来 |

目录结构：

```
01-cost-query-permission-proxy/
├── README.md
├── data/
│   └── cost.csv
├── run.sh
└── src/main/java/erp/proxy/p1/
    ├── AccessDeniedException.java
    ├── CostService.java
    ├── CostServiceImpl.java
    ├── CostServiceSecurityProxy.java
    ├── Demo.java
    └── UserContext.java
```

## 4. 数据与运行

本题数据放在 `data/` 下，用文件读写实现（不涉及数据库）：

- `data/cost.csv`：题目自带样例数据，读取时用相对路径即可（`run.sh` 已 `cd` 到题目目录）。

```bash
# 先进入本题目录（就是 README 所在的这一层）
./run.sh
```

运行后按 `Demo` 里打印的顺序核对结果；建议在 `Demo` 里至少覆盖正常流程 + 1 个异常分支。

## 5. 验收清单

- [ ] 成本会计能查成本与毛利
- [ ] 普通业务员查成本抛 `AccessDeniedException`，消息含 userId 与缺少的角色
- [ ] 未审批业务员查毛利被拒，审批后可查
- [ ] Demo 里业务代码只持有 `CostService` 类型，没有出现 `CostServiceImpl`

## 6. 设计提示

- 代理与真实对象实现同一接口，客户端拿到哪个都不关心。
- 权限判断放在代理里，真实对象就可以专注于数据。

## 7. 常见错误（自查）

- 代理里 `new CostServiceImpl()`，那就没法做单元测试替换了（应该注入）。
- 只校验角色不校验审批状态，毛利数据照样泄露。

## 8. 加分项

- 加 `AuditCostServiceProxy`，把代理套代理，演示'权限 + 审计'两层。

## 9. 提交与评审

完成后把 `src` 目录（或整个题目文件夹）发给我，我会按下面 5 个维度评分并给出改进建议：

| 维度 | 权重 | 关注点 |
| --- | --- | --- |
| 模式落地准确性 | 30 | 角色是否齐备、职责是否与 GoF 意图一致、有没有"为了用而用" |
| 职责划分 | 20 | 类间耦合、单一职责、依赖倒置 |
| 扩展性 | 20 | 新增一种实现/规则时是否需要改动已有代码（开闭原则） |
| 边界与健壮性 | 15 | 空值、并发、异常、非法输入 |
| 代码风格 | 15 | 命名、常量、Javadoc、日志 |
