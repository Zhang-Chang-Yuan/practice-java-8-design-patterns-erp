# 01-3 字典缓存与审计日志（双单例协作）

| 项目 | 内容 |
| --- | --- |
| 题号 | 01-3 |
| 设计模式 | 单例模式（Singleton） |
| 难度 | 综合 |
| 建议用时 | 60 分钟 |
| 运行环境 | JDK 8，无数据库、无第三方依赖 |

## 1. 业务背景

月结批处理里，物料/客户/仓库字典是只读热点数据（每天被查几十万次，绝不能每次读文件）；审计日志要求全进程串行写同一个文件，否则日志行会交错。两个组件都必须唯一，但单元测试需要能重置状态，否则测试之间互相污染。

## 2. 功能需求

1. `DictCache` 用**静态内部类 holder** 实现单例，数据来自 `data/dict.csv`（`type,code,name`），提供 `get(type, code)` 与 `getAll(type)`。
2. `AuditLogger` 用**枚举**实现单例，`log(user, action)` 追加 `时间|用户|动作` 到 `data/audit.log`，多线程写入不能出现半行交错。
3. 两者都提供 `resetForTest()`（清缓存 / 关文件句柄），并在注释里写明生产环境为什么不该开放它。
4. `DictCache` 加载后必须不可变（外部改不了内部 Map），缺失 code 返回 `null` 而不是抛异常（字典查不到是正常业务）。
5. `Demo`：3 个线程各写 34 条审计日志，最后统计文件行数为 102，并打印某物料的中文名。

## 3. 代码骨架

方法体全部是 `TODO`，需要你自己补全；类名、方法签名可以按需增删，但请不要把模式角色写丢。

| 类型 | 形态 | 职责 |
| --- | --- | --- |
| `DictCache` | 类（final） | 字典缓存单例（静态内部类 holder） |
| `AuditLogger` | 类 | 枚举实现的审计日志单例（天然防反射、防序列化破坏） |
| `Demo` | 类 | 本题的演示入口，验收清单里的场景都在这里跑出来 |

目录结构：

```
03-dictionary-cache-and-audit-log-dual-singleton/
├── README.md
├── data/
│   └── dict.csv
├── run.sh
└── src/main/java/erp/singleton/p3/
    ├── AuditLogger.java
    ├── Demo.java
    └── DictCache.java
```

## 4. 数据与运行

本题数据放在 `data/` 下，用文件读写实现（不涉及数据库）：

- `data/dict.csv`：题目自带样例数据，读取时用相对路径即可（`run.sh` 已 `cd` 到题目目录）。

```bash
# 先进入本题目录（就是 README 所在的这一层）
./run.sh
```

运行后按 `Demo` 里打印的顺序核对结果；建议在 `Demo` 里至少覆盖正常流程 + 1 个异常分支。

## 5. 验收清单

- [ ] `DictCache.getInstance() == DictCache.getInstance()`
- [ ] 并发场景下调用 1000 次 `get` 只读一次文件（可以在加载处打日志验证）
- [ ] `getAll("MAT")` 试图 `put` 抛 UnsupportedOperationException
- [ ] 3 线程写 102 条日志，文件正好 102 行且没有半行
- [ ] `AuditLogger.INSTANCE` 能被反射拿到但无法再 new 第二个（enum 特性，注释说明即可）

## 6. 设计提示

- 枚举单例的写法是 `public enum AuditLogger { INSTANCE; ... }`，把方法直接写在枚举里。
- 日志追加建议 `Files.write(file, bytes, StandardOpenOption.CREATE, StandardOpenOption.APPEND)`，并用一把锁包住。
- 字典缓存是典型的享元/单例混合场景：后面第 11 组（享元）会再遇到它。

## 7. 常见错误（自查）

- 把 `Map` 直接返回给调用方，调用方一 `put` 缓存就被污染。
- 用 `FileWriter` 每次 new 完不关闭，Windows 下会锁文件。
- `resetForTest()` 里只清缓存不清'已加载'标志，导致下次调用走不到重新加载分支。

## 8. 加分项

- 给 `AuditLogger` 加按天滚动的日志文件。
- 统计字典命中率（命中/未命中次数）并在 Demo 打印。

## 9. 提交与评审

完成后把 `src` 目录（或整个题目文件夹）发给我，我会按下面 5 个维度评分并给出改进建议：

| 维度 | 权重 | 关注点 |
| --- | --- | --- |
| 模式落地准确性 | 30 | 角色是否齐备、职责是否与 GoF 意图一致、有没有"为了用而用" |
| 职责划分 | 20 | 类间耦合、单一职责、依赖倒置 |
| 扩展性 | 20 | 新增一种实现/规则时是否需要改动已有代码（开闭原则） |
| 边界与健壮性 | 15 | 空值、并发、异常、非法输入 |
| 代码风格 | 15 | 命名、常量、Javadoc、日志 |
