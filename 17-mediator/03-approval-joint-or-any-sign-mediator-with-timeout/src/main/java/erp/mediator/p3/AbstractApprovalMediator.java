package erp.mediator.p3;

import java.util.*;

/**
 * 中介者基类（公共的登记与轨迹）
 */
public abstract class AbstractApprovalMediator implements ApprovalMediator {
    protected final List<Participant> participants = new ArrayList<Participant>();
    protected final List<String> trail = new ArrayList<String>();
    protected final long deadline;

    protected AbstractApprovalMediator(long deadline) {
        // TODO: 保存截止时间戳
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public void join(Participant p) {
        // TODO: 拒绝重复加入
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public void timeout(long nowMillis) {
        // TODO: 超过 deadline 则未决者标记超时并记录轨迹，然后判定整体结果
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    protected void log(String msg) {
        // TODO: 带时间戳写 trail
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }

    public List<String> trail() {
        // TODO: 只读视图
        throw new UnsupportedOperationException("TODO: 尚未实现");
    }
}
