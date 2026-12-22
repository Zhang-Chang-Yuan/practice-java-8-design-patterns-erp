# 23 访问者模式（Visitor）

> 把作用于某对象结构中各元素的操作分离出来，使新增操作不必修改元素类（代价是新增元素类型要改所有访问者）。

## 角色

- Visitor：为每个元素类型声明 visit 方法
- ConcreteVisitor：具体操作
- Element：`accept(Visitor)`（双分派）
- ObjectStructure：元素集合（可选）

## 本组三题

- **23-1 报表元素统计**（基础，30 分钟）：`ReportElement` 接口：`void accept(ElementVisitor v)`、`String getName()`。
- **23-2 BOM 成本与清单导出双访问者**（进阶，55 分钟）：`BomElement` 接口：`void accept(BomVisitor v)`、`String code()`。
- **23-3 单据校验/导出/审计三访问者**（综合，70 分钟）：`DocumentPart` 接口：`void accept(DocumentVisitor v)`、`String title()`。

## 学习建议

1. 核心在'双分派'：先由元素决定调哪个 accept，再由 accept 里的 `visitor.visit(this)` 决定调哪个重载。第三题要你亲口说出访问者的代价。
