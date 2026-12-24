package erp.abstractfactory.p2;

import java.util.HashMap;
import java.util.Map;

/** 中国会计准则科目表。业务键：CASH / AP / REVENUE。 */
public class CasAccountChart extends AbstractAccountChart {
    private static final Map<String, String> CODES = new HashMap<String, String>();
    private static final Map<String, String> NAMES = new HashMap<String, String>();

    static {
        CODES.put("CASH", "1001");
        CODES.put("AP", "2202");
        CODES.put("REVENUE", "6001");
        NAMES.put("CASH", "库存现金");
        NAMES.put("AP", "应付账款");
        NAMES.put("REVENUE", "主营业务收入");
    }

    public CasAccountChart() {
        super(CODES, NAMES);
    }
}
