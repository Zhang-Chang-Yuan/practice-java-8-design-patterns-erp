# 设计模式实战题库 · ERP 业务版

**23 种 GoF 设计模式 × 3 道题 = 69 道**，全部是 ERP 业务场景，Java 8，不用数据库，代码骨架留空——你写，我审。

## 一、怎么用

1. 每题一个文件夹，进去先读 `README.md` 的 **第 2 节（需求）** 和 **第 5 节（验收清单）**，再看 `src` 里的骨架。
2. 骨架里每个方法体都是 `TODO + UnsupportedOperationException`，把方法体补全即可；类名和签名可以按需增删，但**不要把模式角色写丢**。
3. 写完执行 `./run.sh`（内部就是 `javac` + `java`），按验收清单逐条对。
4. 全部打勾后，把 `src` 目录（或整个题目文件夹）发我。我会按下表 5 个维度打分，指出"模式落地"和"扩展性"上的具体问题。

## 二、环境

| 项 | 说明 |
| --- | --- |
| JDK | 8（骨架用 `-source`/`-target 1.8` 语法，不用 `var`、`List.of`、`record`、switch 表达式） |
| 构建 | 无需 Maven/Gradle，`run.sh` 直接 `javac` 到 `target/classes` 再 `java` |
| 数据 | 全部放题目里的 `data/` 目录，用 `Files`/`BufferedReader` 读写；不涉及的题目就直接写死在源码里 |
| 输出 | 需要落盘的题目统一写到题目目录下的 `out/` |
| 依赖 | 零第三方依赖，只用 JDK 自带 API |

## 三、目录结构

```
practice-java-8-design-patterns-erp/
├── README.md                    ← 本文件（总览 + 评分标准）
├── check-all.sh                 ← 一键编译全部 69 题，检查骨架是否完整
├── 01-singleton/
│   ├── README.md                ← 模式意图、角色、三题说明、学习建议
│   ├── 01-global-config-center/
│   │   ├── README.md            ← 本题：业务背景/需求/骨架说明/数据/验收清单/提示/坑
│   │   ├── run.sh               ← 编译并运行本题
│   │   ├── data/                ← 样例数据（有文件读写的题才有）
│   │   └── src/main/java/erp/singleton/p1/  ← 代码骨架
│   ├── 02-document-sequence-generator/
│   └── 03-dictionary-cache-and-audit-log-dual-singleton/
└── ...
```

## 四、题库总表

| 模式 | 三道题 |
| --- | --- |
| 01-singleton | [全局配置中心](01-singleton/01-global-config-center/README.md) · [单据流水号生成器](01-singleton/02-document-sequence-generator/README.md) · [字典缓存与审计日志（双单例协作）](01-singleton/03-dictionary-cache-and-audit-log-dual-singleton/README.md) |
| 02-factory-method | [报表导出器工厂](02-factory-method/01-report-exporter-factory/README.md) · [物流承运商对接工厂](02-factory-method/02-logistics-carrier-factory/README.md) · [入库单解析器工厂（按格式自动识别）](02-factory-method/03-inbound-order-parser-factory-auto-format-detection/README.md) |
| 03-abstract-factory | [报表套件工厂（Excel 族 / PDF 族）](03-abstract-factory/01-report-suite-factory-excel-pdf/README.md) · [多会计准则凭证族](03-abstract-factory/02-multi-accounting-standard-voucher-family/README.md) · [跨境单据族与串族校验](03-abstract-factory/03-cross-border-document-family-mixed-family-validation/README.md) |
| 04-builder | [采购订单构建器](04-builder/01-purchase-order-builder/README.md) · [报表查询条件构建器（防注入）](04-builder/02-report-query-condition-builder-injection-safe/README.md) · [月结流水线构建器（Director 配方）](04-builder/03-month-end-pipeline-builder-director-recipe/README.md) |
| 05-prototype | [销售订单模板克隆](05-prototype/01-sales-order-template-clone/README.md) · [BOM 多级结构深拷贝](05-prototype/02-bom-multi-level-deep-copy/README.md) · [促销方案注册表与版本复制](05-prototype/03-promotion-plan-registry-and-version-copy/README.md) |
| 06-adapter | [老旧库存接口适配](06-adapter/01-legacy-inventory-interface-adapter/README.md) · [银企直连双适配](06-adapter/02-bank-enterprise-direct-link-dual-adapter/README.md) · [税控盘适配：对象适配器 vs 类适配器](06-adapter/03-tax-control-device-adapter-object-vs-class/README.md) |
| 07-bridge | [报表类型 × 导出格式](07-bridge/01-report-type-and-export-format/README.md) · [通知类型 × 发送渠道](07-bridge/02-notification-type-and-sending-channel/README.md) · [单据打印：类型 × 打印机 / 纸张](07-bridge/03-document-printing-type-printer-paper/README.md) |
| 08-composite | [组织架构树统计](08-composite/01-organization-structure-tree-statistics/README.md) · [BOM 多级展开与成本滚加](08-composite/02-bom-multi-level-expansion-and-cost-rollup/README.md) · [菜单权限树与勾选传播](08-composite/03-menu-permission-tree-and-check-propagation/README.md) |
| 09-decorator | [成交价计算装饰链](09-decorator/01-deal-price-calculation-decorator-chain/README.md) · [报表导出装饰：日志/水印/压缩/加密](09-decorator/02-report-export-decorators-log-watermark-compress-encrypt/README.md) · [库存服务装饰：缓存/重试/审计/限流](09-decorator/03-inventory-service-decorators-cache-retry-audit-rate-limit/README.md) |
| 10-facade | [下单门面](10-facade/01-order-placement-facade/README.md) · [月结门面：编排与反向补偿](10-facade/02-month-end-closing-facade-orchestration-and-compensation/README.md) · [供应商对账门面（多源数据 + 差异单）](10-facade/03-supplier-reconciliation-facade-multi-source-discrepancy/README.md) |
| 11-flyweight | [物料主数据享元](11-flyweight/01-material-master-data-flyweight/README.md) · [报表单元格样式享元](11-flyweight/02-report-cell-style-flyweight/README.md) · [字段权限享元与数据脱敏](11-flyweight/03-field-permission-flyweight-and-data-masking/README.md) |
| 12-proxy | [成本查询的权限代理](12-proxy/01-cost-query-permission-proxy/README.md) · [JDK 动态代理统一日志与耗时](12-proxy/02-jdk-dynamic-proxy-unified-logging-and-timing/README.md) · [大报表的虚拟代理与缓存代理](12-proxy/03-large-report-virtual-and-cache-proxy/README.md) |
| 13-chain-of-responsibility | [采购申请分级审批](13-chain-of-responsibility/01-purchase-request-tiered-approval/README.md) · [订单提交校验链](13-chain-of-responsibility/02-order-submission-validation-chain/README.md) · [折扣叠加链（配置驱动 + 互斥）](13-chain-of-responsibility/03-discount-stacking-chain-config-driven-and-exclusive/README.md) |
| 14-command | [库存调整命令与撤销](14-command/01-inventory-adjustment-command-and-undo/README.md) · [批量过账：宏命令与整体回滚](14-command/02-batch-posting-macro-command-and-full-rollback/README.md) · [跨系统 Saga 补偿与断点续跑](14-command/03-cross-system-saga-compensation-and-resume/README.md) |
| 15-interpreter | [促销规则表达式](15-interpreter/01-promotion-rule-expression/README.md) · [报表过滤条件 DSL 解析](15-interpreter/02-report-filter-condition-dsl-parsing/README.md) · [库存预警规则引擎（算术 + 优先级）](15-interpreter/03-inventory-alert-rule-engine-arithmetic-and-precedence/README.md) |
| 16-iterator | [订单集合分页迭代器](16-iterator/01-order-collection-paginated-iterator/README.md) · [BOM 树 DFS/BFS 迭代器](16-iterator/02-bom-tree-dfs-bfs-iterator/README.md) · [过滤迭代器与快照迭代器](16-iterator/03-filtering-and-snapshot-iterator/README.md) |
| 17-mediator | [订单录入界面联动](17-mediator/01-order-entry-ui-coordination/README.md) · [出货流程协调者（WMS/MES/财务）](17-mediator/02-shipment-process-coordinator-wms-mes-finance/README.md) · [审批会签/或签中介者（含超时）](17-mediator/03-approval-joint-or-any-sign-mediator-with-timeout/README.md) |
| 18-memento | [单据编辑器撤销/重做](18-memento/01-document-editor-undo-redo/README.md) · [月结前自动快照与失败回滚](18-memento/02-pre-closing-auto-snapshot-and-failure-rollback/README.md) · [增量备忘录（只存变更字段）](18-memento/03-incremental-memento-changed-fields-only/README.md) |
| 19-observer | [订单状态变更通知](19-observer/01-order-status-change-notification/README.md) · [安全库存告警与三级升级](19-observer/02-safety-stock-alert-and-three-level-escalation/README.md) · [事件总线（异步 + 异常隔离 + 取消订阅）](19-observer/03-event-bus-async-exception-isolation-and-unsubscribe/README.md) |
| 20-state | [订单状态机](20-state/01-order-state-machine/README.md) · [采购申请审批状态与可编辑字段](20-state/02-purchase-request-approval-state-and-editable-fields/README.md) · [表驱动状态机 + 动作策略](20-state/03-table-driven-state-machine-and-action-strategy/README.md) |
| 21-strategy | [客户等级折扣策略](21-strategy/01-customer-tier-discount-strategy/README.md) · [库存分配策略（FIFO/效期/就近）](21-strategy/02-inventory-allocation-strategy-fifo-expiry-nearest/README.md) · [运费计算策略（参数化 + 配置驱动）](21-strategy/03-freight-calculation-strategy-parameterized-config-driven/README.md) |
| 22-template-method | [主数据导入流程](22-template-method/01-master-data-import-process/README.md) · [单据审核流程模板](22-template-method/02-document-review-process-template/README.md) · [对账流程模板（三种匹配粒度）](22-template-method/03-reconciliation-process-template-three-matching-granularities/README.md) |
| 23-visitor | [报表元素统计](23-visitor/01-report-element-statistics/README.md) · [BOM 成本与清单导出双访问者](23-visitor/02-bom-cost-and-list-export-dual-visitor/README.md) · [单据校验/导出/审计三访问者](23-visitor/03-document-validation-export-audit-triple-visitor/README.md) |

## 五、建议练习顺序

不要按 01→23 顺着做，那样前 5 题就把热情耗完了。建议：

1. **第一轮（最常用的四个）**：单例 → 工厂方法 → 策略 → 模板方法。这四个覆盖了 ERP 里 70% 的重构场景。
2. **第二轮（解耦利器）**：建造者 → 装饰器 → 代理 → 观察者 → 责任链。
3. **第三轮（业务建模）**：状态 → 命令 → 备忘录 → 组合 → 迭代器。
4. **第四轮（剩下的）**：适配器 → 外观 → 桥接 → 享元 → 中介者 → 解释器 → 抽象工厂 → 原型 → 访问者。

也可以按业务线练：**订单域**（01-1、04-1、09-1、13-1、19-1、20-1）、**库存域**（06-1、08-2、11-1、16-2、21-2）、**财务域**（03-2、10-2、18-2、22-3）、**集成域**（02-2、06-2、12-2、17-2）。

## 六、我审你代码时用的评分标准

| 维度 | 权重 | 满分表现 | 常见扣分 |
| --- | --- | --- | --- |
| 模式落地准确性 | 30 | 角色齐备（该抽象的抽象、该注入的注入），职责与 GoF 意图一致，没有"为了用而用" | 少一个角色（如没有抽象层）、把模式写成 if-else、模式用错（策略当装饰用） |
| 职责划分 | 20 | 类之间单向依赖，单一职责，依赖倒置（依赖接口不依赖实现） | 业务类直接 new 具体实现、上帝类、循环依赖 |
| 扩展性 | 20 | 新增一种实现/规则不需要改已有类（开闭原则），扩展点在正确的位置 | 加一个实现要改 switch、把扩展点做在调用方 |
| 边界与健壮性 | 15 | 空值、并发、异常、非法输入都有明确处理，金额用 BigDecimal | 空指针、金额用 double、异常吞掉、并发下数据错乱 |
| 代码风格 | 15 | 命名达意、常量提取、Javadoc 写在"为什么"上、日志有用 | 魔法值、方法过长、注释复述代码 |

打分会给到"哪一行、为什么扣"，并给出改法。60 分以下我会要求重写该题。

## 七、提交方式

- 单个题：把 `src` 目录打包或直接贴关键类（我会让你贴全，否则看不出依赖）。
- 一批题：整个题目文件夹 zip。
- 附一句"我改了哪些类、卡在哪"，比只发代码效率高很多。

## 八、几个硬约束（会被扣分）

1. 金额一律 `BigDecimal` + `setScale(2, RoundingMode.HALF_UP)`，出现 `double` 直接扣该题健壮性分。
2. 不使用 Java 8 之后的 API（`var`、`List.of`、`record`、文本块、switch 表达式）。
3. 不引入第三方库（Spring、Lombok、Guava 都不行），只用 JDK 自带。
4. 不连数据库，不改 `data/` 里的原始样例数据（要新数据就新建文件）。
