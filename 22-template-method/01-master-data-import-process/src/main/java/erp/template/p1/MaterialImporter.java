package erp.template.p1;

import java.io.IOException;
import java.nio.file.Path;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/** 物料导入：编码必填、单位必填、编码不可重复。 */
public class MaterialImporter extends AbstractImporter {
    private final Set<String> seenCodes = new HashSet<String>();

    protected List<String[]> read(Path file) throws IOException {
        seenCodes.clear();
        return readCsv(file);
    }

    protected int validate(String[] row, int lineNo, List<String> errors) {
        if (row == null || row.length < 3) {
            errors.add("列数不足，应为 code,name,unit");
            return errors.size();
        }
        String code = row[0];
        String unit = row[2];
        if (code == null || code.trim().isEmpty()) {
            errors.add("物料编码不能为空");
        } else if (!seenCodes.add(code.trim())) {
            errors.add("物料编码重复: " + code.trim());
        }
        if (unit == null || unit.trim().isEmpty()) {
            errors.add("单位不能为空");
        }
        return errors.size();
    }

    protected String convert(String[] row) {
        return row[0] + "|" + row[1] + "|" + row[2];
    }

    protected void persist(List<String> converted) {
        System.out.println("[物料导入] 写入 " + converted.size() + " 条: " + converted);
    }
}
