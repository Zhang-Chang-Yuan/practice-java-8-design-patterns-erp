package erp.abstractfactory.p2;

import java.util.*;

/**
 * 记账服务（只依赖抽象工厂）
 */
public class AccountingService {
    public AccountingService(AccountingFactory factory) {
        // TODO: 注入工厂
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public String closeMonth(List<Map<String, Object>> transactions) {
        // TODO: 记账 + 平衡校验 + 出表；不平衡抛 IllegalStateException
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public String standard() {
        // TODO: 转发
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }
}
