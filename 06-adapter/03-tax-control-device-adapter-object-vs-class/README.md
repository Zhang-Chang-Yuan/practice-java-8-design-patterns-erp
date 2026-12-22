# 06-3 税控盘适配：对象适配器 vs 类适配器

| 项目 | 内容 |
| --- | --- |
| 题号 | 06-3 |
| 设计模式 | 适配器模式（Adapter） |
| 难度 | 综合 |
| 建议用时 | 60 分钟 |
| 运行环境 | JDK 8，无数据库、无第三方依赖 |

## 1. 业务背景

税控盘厂商提供 `TaxSdk`（打印发票、作废、查剩余票量），接口和内部 `InvoiceDevice` 完全不同。同时另一个老分厂系统只认 `LegacyPrinter.printInvoice(code, amount)`，需要把新的 `InvoiceDevice` 反向适配给老系统。

## 2. 功能需求

1. 目标接口 `InvoiceDevice`：`String print(InvoiceData data)`、`void cancel(String invoiceNo, String reason)`、`int remain()`。
2. `TaxSdk`（第三方，不能改）：`boolean doPrint(String json)`、`boolean doVoid(String no, String reason)`、`int stock()`。
3. `TaxSdkAdapter`：**对象适配器**（持有一个 `TaxSdk` 引用）。
4. `TaxSdkClassAdapter`：**类适配器**（`extends TaxSdk implements InvoiceDevice`），并在 README 里写清它为什么比对象适配器更脆弱。
5. 反向适配：`OldSystemAdapter` 把任意 `InvoiceDevice` 适配成 `LegacyPrinter`，让老系统也能用新设备。
6. `Demo` 用同一个 `InvoiceData` 分别走两种适配器，输出一致；再走一次反向适配。

## 3. 代码骨架

方法体全部是 `TODO`，需要你自己补全；类名、方法签名可以按需增删，但请不要把模式角色写丢。

| 类型 | 形态 | 职责 |
| --- | --- | --- |
| `InvoiceData` | 类 | 发票数据 |
| `InvoiceDevice` | 接口 | 内部统一的开票设备接口 |
| `TaxSdk` | 类 | 税控盘厂商 SDK（不能改） |
| `TaxSdkAdapter` | 类 | 对象适配器 |
| `TaxSdkClassAdapter` | 类 | 类适配器（extends TaxSdk） |
| `LegacyPrinter` | 类 | 老系统只认的打印机接口 |
| `OldSystemAdapter` | 类 | 反向适配：把新设备接给老系统 |
| `Demo` | 类 | 本题的演示入口，验收清单里的场景都在这里跑出来 |

目录结构：

```
03-tax-control-device-adapter-object-vs-class/
├── README.md
├── run.sh
└── src/main/java/erp/adapter/p3/
    ├── Demo.java
    ├── InvoiceData.java
    ├── InvoiceDevice.java
    ├── LegacyPrinter.java
    ├── OldSystemAdapter.java
    ├── TaxSdk.java
    ├── TaxSdkAdapter.java
    └── TaxSdkClassAdapter.java
```

## 4. 数据与运行

本题不依赖外部文件，样例数据直接写死在 Java 源码里（见 `Demo` 或常量类）。

```bash
# 先进入本题目录（就是 README 所在的这一层）
./run.sh
```

运行后按 `Demo` 里打印的顺序核对结果；建议在 `Demo` 里至少覆盖正常流程 + 1 个异常分支。

## 5. 验收清单

- [ ] 对象适配器与类适配器输出结果一致（同一个发票号）
- [ ] 类适配器无法适配`final` 的 SDK 类——在 README 里记录你遇到的限制
- [ ] 作废时 reason 为空能被拦住（SDK 返回 false → 抛业务异常）
- [ ] 老系统通过 `OldSystemAdapter` 成功开票
- [ ] `InvoiceData.toJson()` 能处理买家名里的双引号

## 6. 设计提示

- 类适配器靠继承，只能适配一个类；对象适配器靠组合，能适配子类、也能动态换实现，这就是'优先用组合'的具体体现。
- 反向适配（`LegacyPrinter` 是被适配目标）说明适配器是双向可用的思路，关键看哪边不能改。

## 7. 常见错误（自查）

- `TaxSdkClassAdapter` 里又 new 了一个 TaxSdk 字段，那就变回对象适配器了。
- `printInvoice` 里把 `double` 直接 `new BigDecimal(double)`，金额出现 0.30000000000000004。

## 8. 加分项

- 给 `InvoiceDevice` 加一个 `AbstractInvoiceDevice` 抽象类，让两种适配器共享参数校验。

## 9. 提交与评审

完成后把 `src` 目录（或整个题目文件夹）发给我，我会按下面 5 个维度评分并给出改进建议：

| 维度 | 权重 | 关注点 |
| --- | --- | --- |
| 模式落地准确性 | 30 | 角色是否齐备、职责是否与 GoF 意图一致、有没有"为了用而用" |
| 职责划分 | 20 | 类间耦合、单一职责、依赖倒置 |
| 扩展性 | 20 | 新增一种实现/规则时是否需要改动已有代码（开闭原则） |
| 边界与健壮性 | 15 | 空值、并发、异常、非法输入 |
| 代码风格 | 15 | 命名、常量、Javadoc、日志 |
