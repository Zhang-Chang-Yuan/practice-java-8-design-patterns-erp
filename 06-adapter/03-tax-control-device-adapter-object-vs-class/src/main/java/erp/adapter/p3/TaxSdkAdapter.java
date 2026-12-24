package erp.adapter.p3;

import java.util.Objects;

/** 对象适配器：通过组合持有 TaxSdk。 */
public class TaxSdkAdapter implements InvoiceDevice {
    private final TaxSdk sdk;

    public TaxSdkAdapter() {
        this(new TaxSdk());
    }

    public TaxSdkAdapter(TaxSdk sdk) {
        this.sdk = Objects.requireNonNull(sdk, "sdk 不能为空");
    }

    public String print(InvoiceData data) {
        if (data == null || data.getInvoiceNo() == null || data.getInvoiceNo().trim().isEmpty()) {
            throw new IllegalArgumentException("发票数据或发票号不能为空");
        }
        String json = data.toJson();
        if (!sdk.doPrint(json)) {
            throw new IllegalStateException("税控盘开票失败: " + json);
        }
        return data.getInvoiceNo();
    }

    public void cancel(String invoiceNo, String reason) {
        if (invoiceNo == null || invoiceNo.trim().isEmpty()) {
            throw new IllegalArgumentException("invoiceNo 不能为空");
        }
        // 空 reason 交给 SDK 校验并返回 false，再翻译成业务异常
        if (!sdk.doVoid(invoiceNo, reason)) {
            throw new IllegalStateException("税控盘作废失败: 发票号=" + invoiceNo
                    + ", 原因=" + reason);
        }
    }

    public int remain() {
        return sdk.stock();
    }
}
