package software.ulpgc;

import java.io.IOException;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.nio.charset.StandardCharsets;

public class EmployeeSummaryWriter {

    public void write(EmployeeSummary summary, OutputStream output)
            throws IOException {
        OutputStreamWriter writer = new OutputStreamWriter(
                output, StandardCharsets.UTF_8);

        for (Gender gender : Gender.values()) {
            writer.write(gender + ": " + summary.count(gender));
            writer.write(System.lineSeparator());
        }

        writer.flush();
    }
}