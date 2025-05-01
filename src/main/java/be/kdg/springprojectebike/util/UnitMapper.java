package be.kdg.springprojectebike.util;

import be.kdg.springprojectebike.domain.test.enums.Unit;

import java.util.HashMap;
import java.util.Map;

public class UnitMapper {

    public static Unit determineUnit(String header) {
        String lowerHeader = header.toLowerCase();

        Map<String, Unit> unitMap = new HashMap<>();
        unitMap.put("volt", Unit.VOLT);
        unitMap.put("voltage", Unit.VOLT);
        unitMap.put("ampere", Unit.AMPERE);
        unitMap.put("current", Unit.AMPERE);
        unitMap.put("percent", Unit.PERCENTAGE);
        unitMap.put("%", Unit.PERCENTAGE);
        unitMap.put("celsius", Unit.CELSIUS);
        unitMap.put("temp", Unit.CELSIUS);
        unitMap.put("newton", Unit.NEWTON);
        unitMap.put("meter", Unit.NEWTON_METER);
        unitMap.put("km/h", Unit.KM_PER_HOUR);
        unitMap.put("speed", Unit.KM_PER_HOUR);
        unitMap.put("rpm", Unit.RPM);
        unitMap.put("watt", Unit.WATT);
        unitMap.put("power", Unit.WATT);
        unitMap.put("hertz", Unit.HERTZ);
        unitMap.put("hz", Unit.HERTZ);
        unitMap.put("frequency", Unit.HERTZ);
        unitMap.put("degree", Unit.DEGREE);
        unitMap.put("angle", Unit.DEGREE);

        for (Map.Entry<String, Unit> entry : unitMap.entrySet()) {
            if (lowerHeader.contains(entry.getKey())) {
                if (entry.getKey().equals("newton") && lowerHeader.contains("meter")) {
                    return Unit.NEWTON_METER;
                }
                if (entry.getKey().equals("newton") && !lowerHeader.contains("meter")) {
                    return Unit.NEWTON;
                }
                return entry.getValue();
            }
        }

        return Unit.UNSPECIFIED;
    }
}
