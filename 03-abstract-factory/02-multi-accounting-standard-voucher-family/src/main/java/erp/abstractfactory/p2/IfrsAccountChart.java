package erp.abstractfactory.p2;

import java.util.HashMap;
import java.util.Map;

/** IFRS 科目表。业务键：CASH / AP / REVENUE。 */
public class IfrsAccountChart extends AbstractAccountChart {
    private static final Map<String, String> CODES = new HashMap<String, String>();
    private static final Map<String, String> NAMES = new HashMap<String, String>();

    static {
        CODES.put("CASH", "1000");
        CODES.put("AP", "2000");
        CODES.put("REVENUE", "4000");
        NAMES.put("CASH", "Cash");
        NAMES.put("AP", "TradePayable");
        NAMES.put("REVENUE", "Revenue");
    }

    public IfrsAccountChart() {
        super(CODES, NAMES);
    }
}
