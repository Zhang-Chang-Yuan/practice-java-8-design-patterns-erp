package erp.strategy.p3;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.UncheckedIOException;
import java.math.BigDecimal;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** 策略注册表：从 freight-rules.csv 构造策略实例。 */
public class FreightStrategyRegistry {
    private final Map<String, FreightStrategy> byCarrier =
            new LinkedHashMap<String, FreightStrategy>();
    private final Path file;

    public FreightStrategyRegistry() {
        this(Paths.get("data/freight-rules.csv"));
    }

    public FreightStrategyRegistry(Path file) {
        if (file == null) {
            throw new IllegalArgumentException("file 不能为空");
        }
        this.file = file;
    }

    public void load() {
        Map<String, FreightStrategy> loaded = new LinkedHashMap<String, FreightStrategy>();
        int lineNo = 0;
        try (BufferedReader reader = Files.newBufferedReader(file, StandardCharsets.UTF_8)) {
            String line;
            while ((line = reader.readLine()) != null) {
                lineNo++;
                if (lineNo == 1 && line.startsWith("\uFEFF")) {
                    line = line.substring(1);
                }
                String trimmed = line.trim();
                if (trimmed.isEmpty() || trimmed.startsWith("#")) {
                    continue;
                }
                String[] cols = trimmed.split(",", -1);
                if (cols.length != 4) {
                    throw new IllegalArgumentException("freight-rules.csv 第 " + lineNo
                            + " 行应有 4 列: " + line);
                }
                String carrier = cols[0].trim();
                String code = cols[1].trim();
                String param1 = cols[2].trim();
                String param2 = cols[3].trim();
                if ("carrier".equalsIgnoreCase(carrier)) {
                    continue; // 可选表头
                }
                if (carrier.isEmpty() || code.isEmpty() || param1.isEmpty()) {
                    throw new IllegalArgumentException("freight-rules.csv 第 " + lineNo
                            + " 行 carrier/strategyCode/param1 不能为空");
                }
                BigDecimal p1 = decimal(param1, lineNo, "param1");
                FreightStrategy strategy;
                if ("WEIGHT_TIER".equals(code)) {
                    if (param2.isEmpty()) {
                        throw new IllegalArgumentException("freight-rules.csv 第 " + lineNo
                                + " 行 WEIGHT_TIER 缺少 param2");
                    }
                    strategy = new WeightTierStrategy(p1, decimal(param2, lineNo, "param2"));
                } else if ("VOLUMETRIC".equals(code)) {
                    strategy = new VolumetricStrategy(p1);
                } else if ("BASE_PLUS".equals(code)) {
                    if (param2.isEmpty()) {
                        throw new IllegalArgumentException("freight-rules.csv 第 " + lineNo
                                + " 行 BASE_PLUS 缺少 param2");
                    }
                    strategy = new BasePlusStrategy(p1, decimal(param2, lineNo, "param2"));
                } else {
                    throw new IllegalArgumentException("freight-rules.csv 第 " + lineNo
                            + " 行未知 strategyCode: " + code + ", carrier=" + carrier);
                }
                loaded.put(carrier, strategy);
            }
        } catch (IOException e) {
            throw new UncheckedIOException("读取运费规则失败: " + file, e);
        }
        byCarrier.clear();
        byCarrier.putAll(loaded);
    }

    public FreightStrategy of(String carrier) {
        if (carrier == null || carrier.trim().isEmpty()) {
            throw new IllegalArgumentException("carrier 不能为空，支持承运商: "
                    + byCarrier.keySet());
        }
        FreightStrategy strategy = byCarrier.get(carrier.trim());
        if (strategy == null) {
            throw new IllegalArgumentException("未知承运商: " + carrier
                    + "，支持承运商: " + byCarrier.keySet());
        }
        return strategy;
    }

    public List<String> carriers() {
        return Collections.unmodifiableList(new ArrayList<String>(byCarrier.keySet()));
    }

    private static BigDecimal decimal(String text, int lineNo, String column) {
        try {
            return new BigDecimal(text);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("freight-rules.csv 第 " + lineNo
                    + " 行 " + column + " 不是合法数字: " + text, e);
        }
    }
}
