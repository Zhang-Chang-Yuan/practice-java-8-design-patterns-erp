# 08 组合模式（Composite）

> 把对象组合成树形结构来表示'部分-整体'层次，让客户端对单个对象和组合对象的使用具有一致性。

## 角色

- Component：统一接口（叶子与容器都实现）
- Leaf：叶子节点
- Composite：容器节点，持有子节点并递归转发
- Client：只依赖 Component

## 本组三题

- **08-1 组织架构树统计**（基础，30 分钟）：`OrgUnit` 抽象：`String name()`、`int headcount()`、`BigDecimal monthlyBudget()`、`void print(String indent)`。
- **08-2 BOM 多级展开与成本滚加**（进阶，50 分钟）：`BomComponent` 抽象：`String code()`、`BigDecimal unitCost()`、`BigDecimal totalCost(BigDecimal qty)`、`void explode(int level, BigDecimal parentQty, List<String> out)`。
- **08-3 菜单权限树与勾选传播**（综合，65 分钟）：`MenuNode` 抽象：`id/name/parent`、`isLeaf()`、`add(MenuNode)`（叶子调用抛异常）、`List<String> permissionCodes()`、`int checkState()`、`setChecked(boolean)`、`render(StringBuilder sb, int level)`。

## 学习建议

1. 第一题是标准树 + 递归汇总；第二题是 BOM，注意'用量累乘'；第三题加上'父引用 + 勾选传播'，这是真实后台系统里最容易写错的地方。
