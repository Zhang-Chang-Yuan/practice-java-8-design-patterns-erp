# 15 解释器模式（Interpreter）

> 给定一门语言，定义它的文法表示，并定义一个解释器来解释语言中的句子。适合'规则经常变、但文法不复杂'的场景。

## 角色

- AbstractExpression：解释接口
- TerminalExpression：终结符（叶子）
- NonterminalExpression：非终结符（组合）
- Context：解释时需要的全局信息

## 本组三题

- **15-1 促销规则表达式**（基础，35 分钟）：`Expression` 接口：`boolean interpret(Condition ctx)`、`String toString()`。
- **15-2 报表过滤条件 DSL 解析**（进阶，70 分钟）：`Condition` 接口：`boolean test(Map<String, Object> row)`、`String toString()`。
- **15-3 库存预警规则引擎（算术 + 优先级）**（综合，80 分钟）：统一 `Node` 接口：`BigDecimal number(Context ctx)`、`boolean bool(Context ctx)`（不符合类型的调用抛 `UnsupportedOperationException`）。

## 学习建议

1. 第一题手工拼语法树，重点是'组合'；第二题要真的写一个小解析器（递归下降）；第三题加算术与优先级，是最接近真实规则引擎的一题。
