# 09-2 报表导出装饰：日志/水印/压缩/加密

| 项目 | 内容 |
| --- | --- |
| 题号 | 09-2 |
| 设计模式 | 装饰器模式（Decorator） |
| 难度 | 进阶 |
| 建议用时 | 55 分钟 |
| 运行环境 | JDK 8，无数据库、无第三方依赖 |

## 1. 业务背景

财务报表导出要满足合规：日志留痕、加水印、超过 10MB 压缩、敏感报表加密。不是每份报表都要全套，要能自由组合。而且顺序有讲究——先加密再加水印是没意义的，加密后的字节流没法按行塞水印。

## 2. 功能需求

1. `ReportExporter` 接口：`byte[] export(ReportData data)`、`String describe()`。
2. `PlainTextExporter`：把 `ReportData` 的标题与行拼成 UTF-8 文本。
3. 四个装饰器：`LoggingExporter`（打印耗时与字节数，返回原数据）、`WatermarkExporter`（每行末尾加 `【内部资料】`）、`CompressExporter`（真 GZIP：`GZIPOutputStream`）、`EncryptExporter`（简单 XOR + Base64，注释说明生产要用 AES）。
4. `describe()` 要能拼出 `Plain -> Watermark -> Gzip -> Encrypt` 这样的链路描述。
5. `Demo` 演示两种顺序：`Watermark → Gzip → Encrypt`（正确）与 `Encrypt → Watermark`（错误，水印加在密文上），并说明为什么错。
6. 压缩后要能解压回来验证内容一致（在 Demo 里做一次 round-trip）。

## 3. 代码骨架

方法体全部是 `TODO`，需要你自己补全；类名、方法签名可以按需增删，但请不要把模式角色写丢。

| 类型 | 形态 | 职责 |
| --- | --- | --- |
| `ReportData` | 类 | 报表数据 |
| `ReportExporter` | 接口 | 导出组件 |
| `PlainTextExporter` | 类 | 基础导出（纯文本） |
| `AbstractExporterDecorator` | 抽象类 | 装饰器基类 |
| `WatermarkExporter` | 类 | 水印装饰器 |
| `CompressExporter` | 类 | GZIP 压缩装饰器 |
| `EncryptExporter` | 类 | 加密装饰器（XOR + Base64） |
| `LoggingExporter` | 类 | 日志装饰器 |
| `Demo` | 类 | 本题的演示入口，验收清单里的场景都在这里跑出来 |

目录结构：

```
02-report-export-decorators-log-watermark-compress-encrypt/
├── README.md
├── run.sh
└── src/main/java/erp/decorator/p2/
    ├── AbstractExporterDecorator.java
    ├── CompressExporter.java
    ├── Demo.java
    ├── EncryptExporter.java
    ├── LoggingExporter.java
    ├── PlainTextExporter.java
    ├── ReportData.java
    ├── ReportExporter.java
    └── WatermarkExporter.java
```

## 4. 数据与运行

本题不依赖外部文件，样例数据直接写死在 Java 源码里（见 `Demo` 或常量类）。

```bash
# 先进入本题目录（就是 README 所在的这一层）
./run.sh
```

运行后按 `Demo` 里打印的顺序核对结果；建议在 `Demo` 里至少覆盖正常流程 + 1 个异常分支。

## 5. 验收清单

- [ ] 正确顺序输出能解压还原（round-trip 内容一致）
- [ ] 错误顺序（Encrypt 在 Watermark 里面）时水印被加密，Demo 明确指出这是错的
- [ ] `describe()` 与真实装饰顺序一致
- [ ] 日志装饰器打印的字节数是它拿到的（压缩前后）真实长度
- [ ] 整条链里没有任何 `new` 具体 exporter 的硬编码（除了 Demo）

## 6. 设计提示

- 装饰器处理的是 `byte[]`，每一步都可能改变长度与编码，所以顺序就是语义。
- GZIP 的动态缓冲区用 `ByteArrayOutputStream`，别忘了 `finish()`。

## 7. 常见错误（自查）

- 水印装饰器用 `new String(bytes)` 不指定编码，中文变问号。
- 压缩装饰器把 delegate 的输出截断了（没 flush）。

## 8. 加分项

- 加 `SplitExporter`：超过 N 行自动拆成多个文件，返回 zip。

## 9. 提交与评审

完成后把 `src` 目录（或整个题目文件夹）发给我，我会按下面 5 个维度评分并给出改进建议：

| 维度 | 权重 | 关注点 |
| --- | --- | --- |
| 模式落地准确性 | 30 | 角色是否齐备、职责是否与 GoF 意图一致、有没有"为了用而用" |
| 职责划分 | 20 | 类间耦合、单一职责、依赖倒置 |
| 扩展性 | 20 | 新增一种实现/规则时是否需要改动已有代码（开闭原则） |
| 边界与健壮性 | 15 | 空值、并发、异常、非法输入 |
| 代码风格 | 15 | 命名、常量、Javadoc、日志 |
