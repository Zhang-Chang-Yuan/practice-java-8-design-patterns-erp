# 11-3 字段权限享元与数据脱敏

| 项目 | 内容 |
| --- | --- |
| 题号 | 11-3 |
| 设计模式 | 享元模式（Flyweight） |
| 难度 | 综合 |
| 建议用时 | 60 分钟 |
| 运行环境 | JDK 8，无数据库、无第三方依赖 |

## 1. 业务背景

权限校验时每行数据都要判断'当前用户能否看这个字段'。字段权限配置（角色→字段→可见性）是固定的小集合，但每次请求都重新解析一遍 JSON 配置，QPS 上万时 CPU 直接打满。

## 2. 功能需求

1. `FieldPermission`（内在状态，不可变）：`fieldName`、`maskType`（VISIBLE/MASK/HIDE）、`maskRule`。
2. `PermissionFactory`：按 `role + field` 缓存，懒加载自 `data/permissions.csv`（role,field,maskType,maskRule），提供 `size()`。
3. `UserContext`（外在状态）：userId、role、dept，作为方法参数传入，**不允许**存进享元。
4. `DataMasker.mask(String value, FieldPermission p)`：HIDE 返回 `***`；MASK 按规则脱敏（`phone` → 138****8888、`money` → 保留 2 位、`name` → 张*）。
5. `DataMasker.maskRow(Map<String,String> row, UserContext user, PermissionFactory f)`：整行按用户角色脱敏。
6. `Demo`：1000 行 × 5 字段，两种角色各跑一次，打印工厂缓存大小与脱敏样例。

## 3. 代码骨架

方法体全部是 `TODO`，需要你自己补全；类名、方法签名可以按需增删，但请不要把模式角色写丢。

| 类型 | 形态 | 职责 |
| --- | --- | --- |
| `FieldPermission` | 类（final） | 字段权限享元（不可变） |
| `PermissionFactory` | 类 | 权限享元工厂（懒加载 CSV） |
| `UserContext` | 类 | 用户上下文（外在状态） |
| `DataMasker` | 类 | 脱敏器（外在状态由参数传入） |
| `Demo` | 类 | 本题的演示入口，验收清单里的场景都在这里跑出来 |

目录结构：

```
03-field-permission-flyweight-and-data-masking/
├── README.md
├── data/
│   └── permissions.csv
├── run.sh
└── src/main/java/erp/flyweight/p3/
    ├── DataMasker.java
    ├── Demo.java
    ├── FieldPermission.java
    ├── PermissionFactory.java
    └── UserContext.java
```

## 4. 数据与运行

本题数据放在 `data/` 下，用文件读写实现（不涉及数据库）：

- `data/permissions.csv`：题目自带样例数据，读取时用相对路径即可（`run.sh` 已 `cd` 到题目目录）。

```bash
# 先进入本题目录（就是 README 所在的这一层）
./run.sh
```

运行后按 `Demo` 里打印的顺序核对结果；建议在 `Demo` 里至少覆盖正常流程 + 1 个异常分支。

## 5. 验收清单

- [ ] 1000 行 × 5 字段只加载一次 CSV（在 load 里打日志验证）
- [ ] `PermissionFactory.size()` 等于 CSV 行数（10），不随行数增长
- [ ] SALES 角色看到 `amount` 脱敏、`cost` 为 `***`；FINANCE 看到原值
- [ ] 金额脱敏保留 2 位且千分位可选
- [ ] `maskRow` 不修改入参 Map（Demo 前后对比）

## 6. 设计提示

- 享元存'配置'，用户信息作为参数传进来，这是内在/外在状态分离的标准做法。
- 懒加载 + 双重检查，避免并发第一次请求时反复解析文件。

## 7. 常见错误（自查）

- 把 `UserContext` 塞进 `FieldPermission`，一个用户改了权限，所有用户都受影响。
- HIDE 时返回空字符串而不是 `***`，前端以为是没数据。
- 脱敏用正则每行编译一次，QPS 高了更慢（`Pattern` 要缓存）。

## 8. 加分项

- 给 `FieldPermission` 加 `cacheKey()`，用组合 key 减少字符串拼接。

## 9. 提交与评审

完成后把 `src` 目录（或整个题目文件夹）发给我，我会按下面 5 个维度评分并给出改进建议：

| 维度 | 权重 | 关注点 |
| --- | --- | --- |
| 模式落地准确性 | 30 | 角色是否齐备、职责是否与 GoF 意图一致、有没有"为了用而用" |
| 职责划分 | 20 | 类间耦合、单一职责、依赖倒置 |
| 扩展性 | 20 | 新增一种实现/规则时是否需要改动已有代码（开闭原则） |
| 边界与健壮性 | 15 | 空值、并发、异常、非法输入 |
| 代码风格 | 15 | 命名、常量、Javadoc、日志 |
