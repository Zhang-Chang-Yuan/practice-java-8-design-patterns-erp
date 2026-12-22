# 01-1 全局配置中心

| 项目 | 内容 |
| --- | --- |
| 题号 | 01-1 |
| 设计模式 | 单例模式（Singleton） |
| 难度 | 基础 |
| 建议用时 | 30 分钟 |
| 运行环境 | JDK 8，无数据库、无第三方依赖 |

## 1. 业务背景

ERP 有 20 多个模块都要读同一份部署配置（数据库地址、默认税率、打印份数、是否开启调试）。早期每个模块各自 `new ConfigReader()`，结果运维改完配置后 A 模块生效、B 模块还是旧值，排查半天。现在要求全进程只有一份配置，改一次处处可见。

## 2. 功能需求

1. `AppConfig` 全进程唯一、构造器私有，首次使用时才加载 `data/config.properties`（懒加载）。
2. 提供 `get(String key)`、`get(String key, String def)`、`getInt`、`getBoolean`。
3. `reload()` 重新读文件，过程中不能出现'读到一半的空 Map'（先构建新 Map，再整体替换引用）。
4. 高并发下只初始化一次：`Demo` 里 8 个线程同时 `getInstance()`，初始化日志只能出现一次。
5. 不要用 `synchronized` 修饰整个 `get` 方法，并在注释里说明你选的是哪种写法（双重检查 / 静态内部类 / 枚举）。

## 3. 代码骨架

方法体全部是 `TODO`，需要你自己补全；类名、方法签名可以按需增删，但请不要把模式角色写丢。

| 类型 | 形态 | 职责 |
| --- | --- | --- |
| `AppConfig` | 类（final） | 全局唯一的配置访问点 |
| `Demo` | 类 | 本题的演示入口，验收清单里的场景都在这里跑出来 |

目录结构：

```
01-global-config-center/
├── README.md
├── data/
│   └── config.properties
├── run.sh
└── src/main/java/erp/singleton/p1/
    ├── AppConfig.java
    └── Demo.java
```

## 4. 数据与运行

本题数据放在 `data/` 下，用文件读写实现（不涉及数据库）：

- `data/config.properties`：题目自带样例数据，读取时用相对路径即可（`run.sh` 已 `cd` 到题目目录）。

```bash
# 先进入本题目录（就是 README 所在的这一层）
./run.sh
```

运行后按 `Demo` 里打印的顺序核对结果；建议在 `Demo` 里至少覆盖正常流程 + 1 个异常分支。

## 5. 验收清单

- [ ] 反射调用私有构造器会抛 IllegalStateException
- [ ] 8 线程并发首次调用只打印一次初始化日志
- [ ] 改文件后 `reload()` 能读到新值
- [ ] `getInt("tax.default.rate")` 这类非整数 key 有清晰异常
- [ ] `Demo` 打印两次 `getInstance().hashCode()` 相同

## 6. 设计提示

- 双重检查锁定必须给实例字段加 `volatile`，否则别的线程可能拿到'构造了一半'的对象。
- 静态内部类 holder 写法天然线程安全且懒加载，是最省心的选择。
- `Properties.load(InputStream)` 按 ISO-8859-1 解码，中文会乱码 —— 用 `InputStreamReader(file, StandardCharsets.UTF_8)`。

## 7. 常见错误（自查）

- 只加 synchronized 忘了 volatile。
- 把锁加在每次 `get()` 上，配置读取变成串行瓶颈。
- `reload()` 里先 `props.clear()` 再 `putAll()`，中间窗口期别的线程读到空配置。

## 8. 加分项

- 提供 `getAll()` 返回 `Collections.unmodifiableMap` 只读视图。
- 记录最后一次 reload 时间并在 Demo 打印。

## 9. 提交与评审

完成后把 `src` 目录（或整个题目文件夹）发给我，我会按下面 5 个维度评分并给出改进建议：

| 维度 | 权重 | 关注点 |
| --- | --- | --- |
| 模式落地准确性 | 30 | 角色是否齐备、职责是否与 GoF 意图一致、有没有"为了用而用" |
| 职责划分 | 20 | 类间耦合、单一职责、依赖倒置 |
| 扩展性 | 20 | 新增一种实现/规则时是否需要改动已有代码（开闭原则） |
| 边界与健壮性 | 15 | 空值、并发、异常、非法输入 |
| 代码风格 | 15 | 命名、常量、Javadoc、日志 |
