# 23-3 单据校验/导出/审计三访问者

| 项目 | 内容 |
| --- | --- |
| 题号 | 23-3 |
| 设计模式 | 访问者模式（Visitor） |
| 难度 | 综合 |
| 建议用时 | 70 分钟 |
| 运行环境 | JDK 8，无数据库、无第三方依赖 |

## 1. 业务背景

单据（表头、明细、合计、附注）要支持校验（必填、金额一致）、导出 XML、审计统计（各类型数量与金额）。元素类很稳定，操作三天两头加。团队为'该不该用访问者'吵了一架，你要用代码和文字给出结论。

## 2. 功能需求

1. `DocumentPart` 接口：`void accept(DocumentVisitor v)`、`String title()`。
2. 四个元素：`HeaderPart`（单号、客户）、`DetailPart`（明细行）、`TotalPart`（合计金额）、`NotePart`（附注文本）。
3. `DocumentVisitor`：四个 visit 重载。
4. 三个访问者：`ValidationVisitor`（累计错误：单号必填、明细非空、合计 = 明细之和）、`XmlVisitor`（拼 XML）、`AuditVisitor`（统计各类型数量与总金额）。
5. `Demo`：一个正常单据 + 一个合计对不上的单据，三个访问者各跑一次。
6. README 里必须写清：新增一个'导出 JSON'要改几个类；新增一种'折扣行'元素要改几个类。

## 3. 代码骨架

方法体全部是 `TODO`，需要你自己补全；类名、方法签名可以按需增删，但请不要把模式角色写丢。

| 类型 | 形态 | 职责 |
| --- | --- | --- |
| `DocumentPart` | 接口 | 单据元素 |
| `HeaderPart` | 类 | 表头 |
| `DetailPart` | 类 | 明细 |
| `TotalPart` | 类 | 合计 |
| `NotePart` | 类 | 附注 |
| `DocumentVisitor` | 接口 | 单据访问者 |
| `ValidationVisitor` | 类 | 校验访问者 |
| `XmlVisitor` | 类 | XML 导出访问者 |
| `AuditVisitor` | 类 | 审计统计访问者 |
| `Demo` | 类 | 本题的演示入口，验收清单里的场景都在这里跑出来 |

目录结构：

```
03-document-validation-export-audit-triple-visitor/
├── README.md
├── run.sh
└── src/main/java/erp/visitor/p3/
    ├── AuditVisitor.java
    ├── Demo.java
    ├── DetailPart.java
    ├── DocumentPart.java
    ├── DocumentVisitor.java
    ├── HeaderPart.java
    ├── NotePart.java
    ├── TotalPart.java
    ├── ValidationVisitor.java
    └── XmlVisitor.java
```

## 4. 数据与运行

本题不依赖外部文件，样例数据直接写死在 Java 源码里（见 `Demo` 或常量类）。

```bash
# 先进入本题目录（就是 README 所在的这一层）
./run.sh
```

运行后按 `Demo` 里打印的顺序核对结果；建议在 `Demo` 里至少覆盖正常流程 + 1 个异常分支。

## 5. 验收清单

- [ ] 正常单据校验通过，合计不等时校验器报错
- [ ] XML 输出结构合法（标签闭合），能被 XML 解析器读入（加分）
- [ ] 审计统计的四类数量与金额正确
- [ ] 新增 `JsonVisitor` 时一行元素代码都不用改（Demo 里验证）
- [ ] README 里写清'新增元素要改 3 个访问者接口 + 3 个实现'

## 6. 设计提示

- 访问者的代价在'元素变化'方向：加一种元素，所有访问者都要加一个 visit 重载。
- 校验访问者需要跨元素状态（明细合计 vs 合计），所以字段要在访问者里维护。

## 7. 常见错误（自查）

- `accept` 里判断访问者类型再分支，双分派失效。
- 校验器在 `visit(TotalPart)` 里立刻比对，但明细还没访问到（顺序依赖），要先遍历再校验。

## 8. 加分项

- 用 `DocumentStructure` 包一层（ObjectStructure），提供 `validate()` 等便捷方法。

## 9. 提交与评审

完成后把 `src` 目录（或整个题目文件夹）发给我，我会按下面 5 个维度评分并给出改进建议：

| 维度 | 权重 | 关注点 |
| --- | --- | --- |
| 模式落地准确性 | 30 | 角色是否齐备、职责是否与 GoF 意图一致、有没有"为了用而用" |
| 职责划分 | 20 | 类间耦合、单一职责、依赖倒置 |
| 扩展性 | 20 | 新增一种实现/规则时是否需要改动已有代码（开闭原则） |
| 边界与健壮性 | 15 | 空值、并发、异常、非法输入 |
| 代码风格 | 15 | 命名、常量、Javadoc、日志 |

## 10. 实现说明：访问者模式的扩展代价（本题结论）

- **新增一个“导出 JSON”操作**：只需新增 `JsonVisitor implements DocumentVisitor` 一个类；`DocumentPart` 及其 4 个元素类（`HeaderPart`、`DetailPart`、`TotalPart`、`NotePart`）**一行都不用改**。Demo 已用 `JsonVisitor` 验证。
- **新增一种“折扣行”元素**：需要新增元素类（1 个），并在 `DocumentVisitor` 接口增加 `visit(DiscountLinePart)` 重载（1 个接口），同时修改已有所有访问者实现：`ValidationVisitor`、`XmlVisitor`、`AuditVisitor`、`JsonVisitor` 各补一个 `visit` 方法（4 个访问者类）。也就是“新增元素要改访问者接口 + 所有访问者实现”。
- **结论**：访问者适合“元素结构稳定、业务操作经常新增”的场景；如果元素类型频繁新增，访问者会让所有访问者反复改动，此时应慎用或在元素侧用其他扩展机制。`23-3` 的业务恰好是单据元素稳定、校验/导出/审计操作持续增加，因此适合访问者模式。
