# 12-2 JDK 动态代理统一日志与耗时

| 项目 | 内容 |
| --- | --- |
| 题号 | 12-2 |
| 设计模式 | 代理模式（Proxy） |
| 难度 | 进阶 |
| 建议用时 | 55 分钟 |
| 运行环境 | JDK 8，无数据库、无第三方依赖 |

## 1. 业务背景

20 多个 Service 都要加'入口日志 + 耗时统计 + 慢调用告警'，不想每个类都手写一遍，也不想为一个功能引入 Spring AOP。要求用 JDK 自带的动态代理一次搞定。

## 2. 功能需求

1. `ServiceInvocationHandler implements InvocationHandler`：记录方法名、参数、耗时；超过 200ms 打印 `[SLOW]`；异常时打印并原样抛出。
2. `ProxyFactory.create(Object target, Class<?> iface, UserContext user)` 返回代理对象。
3. 在 handler 里做权限校验：构造时传入 `Map<String, String[]>`（方法名 → 允许的角色），无权限抛 `AccessDeniedException`。
4. 要能被代理的对象必须实现接口（JDK 动态代理的限制），在 README 里说明这一点以及 CGLIB 的差别。
5. `Demo`：代理 `CostService` 与 `StockQueryService` 两个不同接口，验证日志、耗时、权限三者都生效。

## 3. 代码骨架

方法体全部是 `TODO`，需要你自己补全；类名、方法签名可以按需增删，但请不要把模式角色写丢。

| 类型 | 形态 | 职责 |
| --- | --- | --- |
| `ProxyFactory` | 类 | 代理工厂 |
| `ServiceInvocationHandler` | 类 | 通用调用处理器 |
| `UserContext` | 类 | 当前用户（与第一题同样的结构，可复用你的写法） |
| `ReportService` | 接口 | 第二个被代理的接口（用于验证通用性） |
| `ReportServiceImpl` | 类 | 报表服务实现 |
| `Demo` | 类 | 本题的演示入口，验收清单里的场景都在这里跑出来 |

目录结构：

```
02-jdk-dynamic-proxy-unified-logging-and-timing/
├── README.md
├── run.sh
└── src/main/java/erp/proxy/p2/
    ├── Demo.java
    ├── ProxyFactory.java
    ├── ReportService.java
    ├── ReportServiceImpl.java
    ├── ServiceInvocationHandler.java
    └── UserContext.java
```

## 4. 数据与运行

本题不依赖外部文件，样例数据直接写死在 Java 源码里（见 `Demo` 或常量类）。

```bash
# 先进入本题目录（就是 README 所在的这一层）
./run.sh
```

运行后按 `Demo` 里打印的顺序核对结果；建议在 `Demo` 里至少覆盖正常流程 + 1 个异常分支。

## 5. 验收清单

- [ ] 同一个 handler 同时代理两个接口，日志格式一致
- [ ] `buildReport` 耗时超过 200ms 时打印 `[SLOW]`
- [ ] 无权限方法被拒，且真实方法没有被调用（在真实实现里打日志验证）
- [ ] 真实方法抛异常时，代理打印后原样抛出（不是包装成 UndeclaredThrowableException）
- [ ] `ProxyFactory.create` 传入不实现 iface 的对象时抛 IllegalArgumentException

## 6. 设计提示

- 动态代理只能代理接口，这是 JDK 的硬限制；`Proxy.newProxyInstance` 的类加载器用 `iface.getClassLoader()`。
- `method.invoke` 抛的是 `InvocationTargetException`，要 `getTargetException()` 取出真实异常再抛。

## 7. 常见错误（自查）

- `invoke` 里没处理 `InvocationTargetException`，业务异常被包成 UndeclaredThrowableException。
- `args` 为 null 时直接 `args.length` 空指针（无参方法很常见）。

## 8. 加分项

- 用注解 `@RequireRole({"COST_ACCOUNTANT"})` 替代 `Map` 配置（需要自定义注解 + 反射读取）。

## 9. 提交与评审

完成后把 `src` 目录（或整个题目文件夹）发给我，我会按下面 5 个维度评分并给出改进建议：

| 维度 | 权重 | 关注点 |
| --- | --- | --- |
| 模式落地准确性 | 30 | 角色是否齐备、职责是否与 GoF 意图一致、有没有"为了用而用" |
| 职责划分 | 20 | 类间耦合、单一职责、依赖倒置 |
| 扩展性 | 20 | 新增一种实现/规则时是否需要改动已有代码（开闭原则） |
| 边界与健壮性 | 15 | 空值、并发、异常、非法输入 |
| 代码风格 | 15 | 命名、常量、Javadoc、日志 |
