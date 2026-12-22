# 22-1 主数据导入流程

| 项目 | 内容 |
| --- | --- |
| 题号 | 22-1 |
| 设计模式 | 模板方法模式（Template Method） |
| 难度 | 基础 |
| 建议用时 | 35 分钟 |
| 运行环境 | JDK 8，无数据库、无第三方依赖 |

## 1. 业务背景

每月要导入供应商的物料、客户、价格三类数据，流程都是'读文件 → 校验 → 转换 → 写入 → 出报告'，只有中间几步不同。现在三份代码复制粘贴，改一个 bug 要改三处。

## 2. 功能需求

1. `AbstractImporter`：`public final ImportResult importFile(Path file)` 固定五步；抽象方法 `read/validate/convert/persist`，钩子 `boolean skipInvalidRows()` 默认 false。
2. 三个子类：`MaterialImporter`、`CustomerImporter`、`PriceImporter`（价格导入 `skipInvalidRows()` 返回 true）。
3. `ImportResult`：成功数、失败数、失败明细（行号 + 原因）、耗时。
4. 模板方法里要处理异常：任何一步抛异常，导入整体失败但**已写入的数据不回滚**（注释说明这个取舍），结果里记录失败步骤。
5. `Demo` 导入 3 个文件，其中一个含脏数据（数量为空、金额为负）。

## 3. 代码骨架

方法体全部是 `TODO`，需要你自己补全；类名、方法签名可以按需增删，但请不要把模式角色写丢。

| 类型 | 形态 | 职责 |
| --- | --- | --- |
| `ImportResult` | 类 | 导入结果 |
| `AbstractImporter` | 抽象类 | 导入模板 |
| `MaterialImporter` | 类 | 物料导入 |
| `CustomerImporter` | 类 | 客户导入 |
| `PriceImporter` | 类 | 价格导入（脏数据跳过） |
| `Demo` | 类 | 本题的演示入口，验收清单里的场景都在这里跑出来 |

目录结构：

```
01-master-data-import-process/
├── README.md
├── data/
│   ├── customer.csv
│   ├── material.csv
│   └── price.csv
├── run.sh
└── src/main/java/erp/template/p1/
    ├── AbstractImporter.java
    ├── CustomerImporter.java
    ├── Demo.java
    ├── ImportResult.java
    ├── MaterialImporter.java
    └── PriceImporter.java
```

## 4. 数据与运行

本题数据放在 `data/` 下，用文件读写实现（不涉及数据库）：

- `data/material.csv`：题目自带样例数据，读取时用相对路径即可（`run.sh` 已 `cd` 到题目目录）。
- `data/customer.csv`：题目自带样例数据，读取时用相对路径即可（`run.sh` 已 `cd` 到题目目录）。
- `data/price.csv`：题目自带样例数据，读取时用相对路径即可（`run.sh` 已 `cd` 到题目目录）。

```bash
# 先进入本题目录（就是 README 所在的这一层）
./run.sh
```

运行后按 `Demo` 里打印的顺序核对结果；建议在 `Demo` 里至少覆盖正常流程 + 1 个异常分支。

## 5. 验收清单

- [ ] 物料导入：2 成功 1 失败（缺编码）
- [ ] 客户导入：1 成功 1 失败（负额度）
- [ ] 价格导入：2 成功 1 失败，且失败的没有中断整批（skipInvalidRows 生效）
- [ ] `importFile` 是 `final`，子类无法改流程
- [ ] 结果里有耗时与失败步骤名

## 6. 设计提示

- 模板方法一定要 `final`，否则子类一覆盖，流程就不受控了。
- `skipInvalidRows` 这种带默认实现的'钩子'，是模板方法里最实用的设计。

## 7. 常见错误（自查）

- 把'跳过脏数据'写成 if 在模板方法里判断子类类型。
- `persist` 里逐行写文件，10 万行慢到不可用（应该先收集再一次写）。

## 8. 加分项

- 加 `DryRunImporter`：只校验不写入，用钩子实现。

## 9. 提交与评审

完成后把 `src` 目录（或整个题目文件夹）发给我，我会按下面 5 个维度评分并给出改进建议：

| 维度 | 权重 | 关注点 |
| --- | --- | --- |
| 模式落地准确性 | 30 | 角色是否齐备、职责是否与 GoF 意图一致、有没有"为了用而用" |
| 职责划分 | 20 | 类间耦合、单一职责、依赖倒置 |
| 扩展性 | 20 | 新增一种实现/规则时是否需要改动已有代码（开闭原则） |
| 边界与健壮性 | 15 | 空值、并发、异常、非法输入 |
| 代码风格 | 15 | 命名、常量、Javadoc、日志 |
