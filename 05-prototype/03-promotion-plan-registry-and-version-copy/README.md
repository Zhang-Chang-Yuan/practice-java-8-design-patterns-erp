# 05-3 促销方案注册表与版本复制

| 项目 | 内容 |
| --- | --- |
| 题号 | 05-3 |
| 设计模式 | 原型模式（Prototype） |
| 难度 | 综合 |
| 建议用时 | 55 分钟 |
| 运行环境 | JDK 8，无数据库、无第三方依赖 |

## 1. 业务背景

促销方案（满减、折扣、赠品、限时）结构复杂，运营每次活动都从'双11 模板''618 模板'复制再改门槛和日期。方案里有规则列表和生效区间，直接共享引用导致改 A 活动把 B 活动也改了，线上出现'两个活动同一个规则对象'的诡异现象。

## 2. 功能需求

1. `PromotionRule implements Cloneable`：`type`（FULL_CUT/DISCOUNT/GIFT）、`threshold`、`amount`，`clone()` 返回独立副本。
2. `PromotionPlan implements Cloneable`：`code/name/start/end/version/List<PromotionRule>`；`clone()` 深拷贝规则列表、`version+1`、`code` 重新生成为 `code + "-COPY" + version`。
3. `PrototypeRegistry`：从 `data/plan-templates.csv` 加载模板并注册，`create(String key)` 返回克隆体；`register(key, plan)` 支持运行时新增。
4. `PromotionPlan.isActive(LocalDate date)` 判断是否在生效区间内。
5. `Demo`：克隆'双11'方案把日期改到 12 月，打印两个方案的 code/version/规则，改克隆体某个规则的 amount 验证原方案不变。

## 3. 代码骨架

方法体全部是 `TODO`，需要你自己补全；类名、方法签名可以按需增删，但请不要把模式角色写丢。

| 类型 | 形态 | 职责 |
| --- | --- | --- |
| `PromotionRule` | 类 | 促销规则（可克隆） |
| `PromotionPlan` | 类 | 促销方案（可克隆） |
| `PrototypeRegistry` | 类 | 原型注册表（从 CSV 加载模板） |
| `Demo` | 类 | 本题的演示入口，验收清单里的场景都在这里跑出来 |

目录结构：

```
03-promotion-plan-registry-and-version-copy/
├── README.md
├── data/
│   └── plan-templates.csv
├── run.sh
└── src/main/java/erp/prototype/p3/
    ├── Demo.java
    ├── PromotionPlan.java
    ├── PromotionRule.java
    └── PrototypeRegistry.java
```

## 4. 数据与运行

本题数据放在 `data/` 下，用文件读写实现（不涉及数据库）：

- `data/plan-templates.csv`：题目自带样例数据，读取时用相对路径即可（`run.sh` 已 `cd` 到题目目录）。

```bash
# 先进入本题目录（就是 README 所在的这一层）
./run.sh
```

运行后按 `Demo` 里打印的顺序核对结果；建议在 `Demo` 里至少覆盖正常流程 + 1 个异常分支。

## 5. 验收清单

- [ ] `create("DOUBLE11")` 返回的方案 version 为 2、code 以 -COPY 结尾
- [ ] 连续克隆两次得到 version 2 和 3，code 不冲突
- [ ] 改克隆体某条规则 amount，原模板不变
- [ ] `isActive` 对边界日（start/end 当天）返回 true
- [ ] 不存在的 key 抛异常且消息含候选 key

## 6. 设计提示

- CSV 里同一个方案多行表示多条规则，按 code 分组是关键（用 `LinkedHashMap<String, PromotionPlan>`）。
- 版本号放在 `clone()` 里递增，而不是放在构造函数里，否则从文件加载时也会被 +1。

## 7. 常见错误（自查）

- 克隆时 `new PromotionPlan(this)` 但规则列表只传引用。
- 用 `code + "-COPY" + version` 生成时没有重置 version，clone 两次都得到 -COPY1。

## 8. 加分项

- 加 `diff(PromotionPlan other)` 输出两个方案的规则差异（运营改活动时很有用）。

## 9. 提交与评审

完成后把 `src` 目录（或整个题目文件夹）发给我，我会按下面 5 个维度评分并给出改进建议：

| 维度 | 权重 | 关注点 |
| --- | --- | --- |
| 模式落地准确性 | 30 | 角色是否齐备、职责是否与 GoF 意图一致、有没有"为了用而用" |
| 职责划分 | 20 | 类间耦合、单一职责、依赖倒置 |
| 扩展性 | 20 | 新增一种实现/规则时是否需要改动已有代码（开闭原则） |
| 边界与健壮性 | 15 | 空值、并发、异常、非法输入 |
| 代码风格 | 15 | 命名、常量、Javadoc、日志 |
