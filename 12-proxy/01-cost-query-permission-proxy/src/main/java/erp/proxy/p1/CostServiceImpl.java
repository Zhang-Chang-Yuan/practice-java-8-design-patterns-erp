package erp.proxy.p1;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.UncheckedIOException;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.HashMap;
import java.util.Map;

/** 真实实现：从 data/cost.csv 加载成本与售价。 */
public class CostServiceImpl implements CostService {
    private final Map<String, BigDecimal[]> data = new HashMap<String, BigDecimal[]>();
    private final Path file = Paths.get("data/cost.csv");

    public CostServiceImpl() {
        int lineNo = 0;
        try (BufferedReader reader = Files.newBufferedReader(file, StandardCharsets.UTF_8)) {
            String line;
            while ((line = reader.readLine()) != null) {
                lineNo++;
                if (lineNo == 1 && line.startsWith("\uFEFF")) {
                    line = line.substring(1);
                }
                if (line.trim().isEmpty() || line.trim().startsWith("#")) {
                    continue;
                }
                String[] cols = line.split(",", -1);
                if (cols.length != 3) {
                    throw new IllegalArgumentException("cost.csv 第 " + lineNo
                            + " 行应有 item,cost,price 三列");
                }
                String item = cols[0].trim();
                if ("item".equalsIgnoreCase(item)) {
                    continue;
                }
                data.put(item, new BigDecimal[]{
                        new BigDecimal(cols[1].trim()),
                        new BigDecimal(cols[2].trim())
                });
            }
        } catch (IOException e) {
            throw new UncheckedIOException("加载成本文件失败: " + file, e);
        } catch (RuntimeException e) {
            throw new IllegalArgumentException("解析成本文件失败第 " + lineNo + " 行: "
                    + e.getMessage(), e);
        }
    }

    public BigDecimal queryCost(String item) {
        BigDecimal[] pair = require(item);
        return pair[0];
    }

    public BigDecimal queryMargin(String item) {
        BigDecimal[] pair = require(item);
        BigDecimal cost = pair[0];
        BigDecimal price = pair[1];
        if (price.compareTo(BigDecimal.ZERO) == 0) {
            throw new IllegalArgumentException("售价为 0，无法计算毛利率: " + item);
        }
        return price.subtract(cost).divide(price, 4, RoundingMode.HALF_UP);
    }

    private BigDecimal[] require(String item) {
        if (item == null || item.trim().isEmpty()) {
            throw new IllegalArgumentException("item 不能为空");
        }
        BigDecimal[] pair = data.get(item.trim());
        if (pair == null) {
            throw new IllegalArgumentException("物料不存在: " + item);
        }
        return pair;
    }
}
