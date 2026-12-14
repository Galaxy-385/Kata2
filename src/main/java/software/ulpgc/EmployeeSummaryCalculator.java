package software.ulpgc;

import java.util.EnumMap;
import java.util.List;
import java.util.Map;

public class EmployeeSummaryCalculator {

    public EmployeeSummary calculate(List<Employee> employees) {
        Map<Gender, Integer> counts = new EnumMap<>(Gender.class);

        for (Gender gender : Gender.values()) {
            counts.put(gender, 0);
        }

        for (Employee employee : employees) {
            counts.merge(employee.gender(), 1, Integer::sum);
        }

        return new EmployeeSummary(counts);
    }
}