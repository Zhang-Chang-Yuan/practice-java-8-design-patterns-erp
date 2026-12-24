package erp.template.p1;

import java.io.IOException;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.nio.file.Path;
import java.util.List;

/** 价格导入（脏数据跳过，继续处理后续行）。 */
public class PriceImporter extends AbstractImporter {
    protected List<String[]> read(Path file) throws IOException {
        return readCsv(file);
    }

    protected int validate(String[] row, int lineNo, List<String> errors) {
        if (row == null || row.length < 2) {
            errors.add("列数不足，应为 item,price");
            return errors.size();
        }
        if (row[0] == null || row[0].trim().isEmpty()) {
            errors.add("物料编码不能为空");
        }
        try {
            BigDecimal price = new BigDecimal(row[1].trim());
            if (price.compareTo(BigDecimal.ZERO) <= 0) {
                errors.add("价格必须为正数: " + row[1]);
            }
        } catch (NumberFormatException e) {
            errors.add("价格不是合法数字: " + row[1]);
        }
        return errors.size();
    }

    protected String convert(String[] row) {
        BigDecimal price = new BigDecimal(row[1].trim()).setScale(2, RoundingMode.HALF_UP);
        return row[0] + "|" + price.toPlainString();
    }

    protected void persist(List<String> converted) {
        System.out.println("[价格导入] 写入 " + converted.size() + " 条: " + converted);
    }

    protected boolean skipInvalidRows() {
        return true;
    }
}
