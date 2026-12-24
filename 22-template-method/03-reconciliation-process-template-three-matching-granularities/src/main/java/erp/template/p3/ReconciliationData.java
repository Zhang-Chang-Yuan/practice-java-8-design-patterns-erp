package erp.template.p3;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;

/** 三种粒度共用的采购/发票样例数据（内存中）。 */
final class ReconciliationData {
    private ReconciliationData() {
    }

    static final class Row {
        private final String poNo;
        private final String item;
        private final LocalDate date;
        private final BigDecimal amount;

        Row(String poNo, String item, LocalDate date, BigDecimal amount) {
            this.poNo = poNo;
            this.item = item;
            this.date = date;
            this.amount = amount;
        }

        String getPoNo() { return poNo; }
        String getItem() { return item; }
        LocalDate getDate() { return date; }
        BigDecimal getAmount() { return amount; }
    }

    static List<Row> purchases() {
        return Arrays.asList(
                new Row("P1", "I1", LocalDate.of(2026, 12, 1), new BigDecimal("100.00")),
                new Row("P1", "I2", LocalDate.of(2026, 12, 1), new BigDecimal("50.00")),
                new Row("P2", "I1", LocalDate.of(2026, 12, 2), new BigDecimal("80.00")),
                new Row("P3", "I3", LocalDate.of(2026, 12, 3), new BigDecimal("70.00")));
    }

    static List<Row> invoices() {
        return Arrays.asList(
                new Row("P1", "I1", LocalDate.of(2026, 12, 1), new BigDecimal("120.00")),
                new Row("P1", "I2", LocalDate.of(2026, 12, 1), new BigDecimal("30.00")),
                new Row("P2", "I1", LocalDate.of(2026, 12, 2), new BigDecimal("90.00")),
                new Row("P3", "I3", LocalDate.of(2026, 12, 4), new BigDecimal("70.00")));
    }
}
