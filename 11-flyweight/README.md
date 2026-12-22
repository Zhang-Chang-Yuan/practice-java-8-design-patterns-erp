# 11 享元模式（Flyweight）

> 用共享技术有效支持大量细粒度对象：把可共享的'内在状态'抽出来复用，把随场景变化的'外在状态'作为参数传入。

## 角色

- Flyweight：不可变的内在状态
- FlyweightFactory：缓存并复用享元
- Client：持有享元引用 + 外在状态
- UnsharedConcreteFlyweight（可选）：不需共享的对象

## 本组三题

- **11-1 物料主数据享元**（基础，30 分钟）：`MaterialFlyweight`：`code/name/spec/unit/taxRate`，全部 `final`，不提供 setter（内在状态必须不可变）。
- **11-2 报表单元格样式享元**（进阶，45 分钟）：`CellStyle`：`font/border/bgColor/align` 四个字段，全 final，**按值实现 `equals/hashCode`**（这是能当缓存 key 的前提）。
- **11-3 字段权限享元与数据脱敏**（综合，60 分钟）：`FieldPermission`（内在状态，不可变）：`fieldName`、`maskType`（VISIBLE/MASK/HIDE）、`maskRule`。

## 学习建议

1. 核心永远是两件事：内在状态不可变、工厂真的在复用。三题都要用'对象数量'或'缓存大小'来证明复用生效，否则你无法说服自己写对了。
