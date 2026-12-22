# 10-3 供应商对账门面（多源数据 + 差异单）

| 项目 | 内容 |
| --- | --- |
| 题号 | 10-3 |
| 设计模式 | 外观模式（Facade） |
| 难度 | 综合 |
| 建议用时 | 70 分钟 |
| 运行环境 | JDK 8，无数据库、无第三方依赖 |

## 1. 业务背景

每月要和 20 家供应商对账：拉采购入库、拉发票、拉付款，三方比对生成差异单，再通知采购员。业务员现在要开 4 个系统、导 4 个 Excel 手工比，一家要半小时。目标是做一个门面，一条命令出差异报告。

## 2. 功能需求

1. `ReconciliationFacade.reconcile(String supplierCode, YearMonth period)` 返回 `ReconciliationReport`。
2. 子系统：`PurchaseClient`（读 `data/purchase.csv`）、`InvoiceClient`（读 `data/invoice.csv`）、`PaymentClient`（可选，读 `data/payment.csv`）。
3. 比对规则：按采购单号分组；入库金额与发票金额差额 > 0.01 记为 `AMOUNT_DIFF`；只有入库没发票记 `MISSING_INVOICE`；只有发票没入库记 `MISSING_GRN`。
4. 门面负责：加载 → 比对 → 生成差异单 → 落盘 `out/diff-<supplier>-<period>.csv` → 打印摘要（三类差异各几条）。
5. 子系统异常（文件缺失/格式错误）翻译成 `ReconciliationException`，不能让 `IOException` 漏出去。
6. `Demo` 跑两个供应商，一个完全匹配、一个有差异。

## 3. 代码骨架

方法体全部是 `TODO`，需要你自己补全；类名、方法签名可以按需增删，但请不要把模式角色写丢。

| 类型 | 形态 | 职责 |
| --- | --- | --- |
| `PurchaseRecord` | 类 | 入库记录 |
| `InvoiceRecord` | 类 | 发票记录 |
| `DiffItem` | 类 | 差异项 |
| `ReconciliationReport` | 类 | 对账报告 |
| `ReconciliationException` | 类 | 对账异常 |
| `PurchaseClient` | 类 | 采购入库数据源（子系统） |
| `InvoiceClient` | 类 | 发票数据源（子系统） |
| `ReconciliationFacade` | 类 | 对账门面 |
| `Demo` | 类 | 本题的演示入口，验收清单里的场景都在这里跑出来 |

目录结构：

```
03-supplier-reconciliation-facade-multi-source-discrepancy/
├── README.md
├── data/
│   ├── invoice.csv
│   └── purchase.csv
├── run.sh
└── src/main/java/erp/facade/p3/
    ├── Demo.java
    ├── DiffItem.java
    ├── InvoiceClient.java
    ├── InvoiceRecord.java
    ├── PurchaseClient.java
    ├── PurchaseRecord.java
    ├── ReconciliationException.java
    ├── ReconciliationFacade.java
    └── ReconciliationReport.java
```

## 4. 数据与运行

本题数据放在 `data/` 下，用文件读写实现（不涉及数据库）：

- `data/purchase.csv`：题目自带样例数据，读取时用相对路径即可（`run.sh` 已 `cd` 到题目目录）。
- `data/invoice.csv`：题目自带样例数据，读取时用相对路径即可（`run.sh` 已 `cd` 到题目目录）。

```bash
# 先进入本题目录（就是 README 所在的这一层）
./run.sh
```

运行后按 `Demo` 里打印的顺序核对结果；建议在 `Demo` 里至少覆盖正常流程 + 1 个异常分支。

## 5. 验收清单

- [ ] S001 出 3 条差异：PO1002 金额差 50、PO1003 缺发票、PO1004 缺入库
- [ ] S002 无差异，摘要显示 0 条
- [ ] `out/diff-S001-2026-12.csv` 生成且能被 Excel 打开
- [ ] 删掉 `data/invoice.csv` 后抛 `ReconciliationException`，消息含文件名
- [ ] Demo 里没有任何 `IOException` 声明或 `throws Exception` 泄漏到业务层

## 6. 设计提示

- 按 `poNo` 分组用 `Map<String, List<Record>>`，后续三种差异都在这个 Map 上做。
- 金额比较用 `a.subtract(b).abs().compareTo(new BigDecimal("0.01")) > 0`，别用 equals。

## 7. 常见错误（自查）

- 先比金额再按单号，结果把不同单号的记录配到一起。
- `Files.readAllLines` 遇到空行没跳过，解析抛越界。

## 8. 加分项

- 把付款数据也加进来，生成'入库-发票-付款'三方差异，并计算未付款金额。

## 9. 提交与评审

完成后把 `src` 目录（或整个题目文件夹）发给我，我会按下面 5 个维度评分并给出改进建议：

| 维度 | 权重 | 关注点 |
| --- | --- | --- |
| 模式落地准确性 | 30 | 角色是否齐备、职责是否与 GoF 意图一致、有没有"为了用而用" |
| 职责划分 | 20 | 类间耦合、单一职责、依赖倒置 |
| 扩展性 | 20 | 新增一种实现/规则时是否需要改动已有代码（开闭原则） |
| 边界与健壮性 | 15 | 空值、并发、异常、非法输入 |
| 代码风格 | 15 | 命名、常量、Javadoc、日志 |
