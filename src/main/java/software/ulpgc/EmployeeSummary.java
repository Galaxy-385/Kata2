package software.ulpgc;

import java.util.Map;

public record EmployeeSummary(Map<Gender, Integer> counts) {

    public EmployeeSummary {
        counts = Map.copyOf(counts);
    }

    public int count(Gender gender) {
        return counts.getOrDefault(gender, 0);
    }
}