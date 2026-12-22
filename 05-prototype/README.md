# 05 原型模式（Prototype）

> 用克隆已有实例的方式创建新对象，避免重复的初始化成本，同时必须搞清楚'深拷贝还是浅拷贝'。

## 角色

- Prototype：声明 clone 的接口
- ConcretePrototype：实现克隆（含深拷贝）
- Client：通过克隆而不是 new 来获得新对象
- Registry（可选）：缓存原型按 key 克隆

## 本组三题

- **05-1 销售订单模板克隆**（基础，30 分钟）：`OrderLine implements Cloneable`：`clone()` 返回独立副本（字段全是不可变类型时可以直接 `super.clone()`，但要注释说明理由）。
- **05-2 BOM 多级结构深拷贝**（进阶，50 分钟）：`BomNode`：`code/name/qty/parent/children`；`addChild(BomNode)` 要维护 parent 引用（子节点已有 parent 时先摘除或抛异常，自己定）。
- **05-3 促销方案注册表与版本复制**（综合，55 分钟）：`PromotionRule implements Cloneable`：`type`（FULL_CUT/DISCOUNT/GIFT）、`threshold`、`amount`，`clone()` 返回独立副本。

## 学习建议

1. 三题都围绕'深拷贝'：第一题是列表，第二题是树，第三题是'树 + 版本号 + 注册表'。做完你应该能一句话说清 `Object.clone()` 什么时候够用、什么时候必须手写。
