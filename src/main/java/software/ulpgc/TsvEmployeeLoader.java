package software.ulpgc;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

public class TsvEmployeeLoader implements EmployeeLoader {

    @Override
    public List<Employee> load(InputStream input) throws IOException {
        List<Employee> employees = new ArrayList<>();

        BufferedReader reader = new BufferedReader(
                new InputStreamReader(input, StandardCharsets.UTF_8));

        String line;
        int lineNumber = 0;

        while ((line = reader.readLine()) != null) {
            lineNumber++;

            if (lineNumber == 1 || line.isBlank()) {
                continue;
            }

            String[] columns = line.split("\t", -1);

            try {
                if (columns.length < 6) {
                    throw new IllegalArgumentException(
                            "Missing required columns.");
                }

                String name = columns[0].trim();

                if (name.isBlank()) {
                    throw new IllegalArgumentException(
                            "Employee name is empty.");
                }

                Gender gender = Gender.from(columns[5]);

                if (gender == Gender.Unknown) {
                    System.err.println(
                            "Warning: line " + lineNumber
                                    + " has an empty gender; assigned Unknown.");
                }

                employees.add(new Employee(name, gender));

            } catch (IllegalArgumentException e) {
                System.err.println(
                        "Warning: skipping invalid line " + lineNumber
                                + ": " + e.getMessage());
            }
        }

        return employees;
    }
}