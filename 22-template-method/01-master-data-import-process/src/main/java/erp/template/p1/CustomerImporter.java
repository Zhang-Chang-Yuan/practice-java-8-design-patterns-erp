package erp.template.p1;

import java.io.IOException;
import java.math.BigDecimal;
import java.nio.file.Path;
import java.util.List;

/** 客户导入：编码/名称必填，信用额度 >= 0。 */
public class CustomerImporter extends AbstractImporter {
    protected List<String[]> read(Path file) throws IOException {
        return readCsv(file);
    }

    protected int validate(String[] row, int lineNo, List<String> errors) {
        if (row == null || row.length < 3) {
            errors.add("列数不足，应为 code,name,creditLimit");
            return errors.size();
        }
        if (row[0] == null || row[0].trim().isEmpty()) {
            errors.add("客户编码不能为空");
        }
        if (row[1] == null || row[1].trim().isEmpty()) {
            errors.add("客户名称不能为空");
        }
        try {
            BigDecimal limit = new BigDecimal(row[2].trim());
            if (limit.compareTo(BigDecimal.ZERO) < 0) {
                errors.add("信用额度不能为负: " + row[2]);
            }
        } catch (NumberFormatException e) {
            errors.add("信用额度不是合法数字: " + row[2]);
        }
        return errors.size();
    }

    protected String convert(String[] row) {
        return row[0] + "|" + row[1] + "|" + row[2];
    }

    protected void persist(List<String> converted) {
        System.out.println("[客户导入] 写入 " + converted.size() + " 条: " + converted);
    }
}
