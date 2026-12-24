package erp.adapter.p3;

/**
 * 类适配器：直接 extends TaxSdk 并实现 InvoiceDevice。
 *
 * <p>限制与代价：类适配器必须继承一个具体类，因此无法适配 final 类；无法适配
 * 第三方库中需要运行时注入的实例；也不能在不改继承结构的前提下切换 SDK 子类。
 * 同时会把 TaxSdk 的所有 public 方法暴露给业务层，耦合更强。对象适配器用组合
 * 可以规避这些问题，因此生产代码优先选择组合。</p>
 */
public class TaxSdkClassAdapter extends TaxSdk implements InvoiceDevice {
    public String print(InvoiceData data) {
        if (data == null || data.getInvoiceNo() == null || data.getInvoiceNo().trim().isEmpty()) {
            throw new IllegalArgumentException("发票数据或发票号不能为空");
        }
        String json = data.toJson();
        if (!super.doPrint(json)) {
            throw new IllegalStateException("税控盘开票失败: " + json);
        }
        return data.getInvoiceNo();
    }

    public void cancel(String invoiceNo, String reason) {
        if (invoiceNo == null || invoiceNo.trim().isEmpty()) {
            throw new IllegalArgumentException("invoiceNo 不能为空");
        }
        if (!super.doVoid(invoiceNo, reason)) {
            throw new IllegalStateException("税控盘作废失败: 发票号=" + invoiceNo
                    + ", 原因=" + reason);
        }
    }

    public int remain() {
        return super.stock();
    }
}
