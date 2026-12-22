# 07 桥接模式（Bridge）

> 把'抽象部分'与'实现部分'分离，使两者可以独立变化。当一个类有两个以上独立变化的维度时，继承会变成类爆炸。

## 角色

- Abstraction：抽象部分，持有 Implementor 引用
- RefinedAbstraction：扩展抽象部分
- Implementor：实现部分接口
- ConcreteImplementor：具体实现

## 本组三题

- **07-1 报表类型 × 导出格式**（基础，35 分钟）：实现化接口 `ReportRenderer`：`String render(String title, List<String[]> rows)`、`String format()`。
- **07-2 通知类型 × 发送渠道**（进阶，45 分钟）：实现化接口 `MessageSender`：`boolean send(String to, String subject, String body)`、`String channel()`。
- **07-3 单据打印：类型 × 打印机 / 纸张**（综合，60 分钟）：实现化接口 `Printer`：`boolean support(String paperType)`、`void print(String content)`、`String name()`。

## 学习建议

1. 第一题用'报表类型 × 输出格式'看清 3×3 继承爆炸；第二题是'通知类型 × 渠道'；第三题要处理'组合是否合法'——桥接不保证任意组合都成立，这是它的代价。
