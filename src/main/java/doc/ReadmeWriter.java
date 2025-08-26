package doc;

import java.io.File;
import java.io.IOException;
import java.io.PrintWriter;

/**
 * Author - Bhavya Joshi
 * Date - 26/08/2025
 */
public class ReadmeWriter {
    public static void writeReadme(String folder, String aiSummary, String diagramPath) throws IOException {
        try (PrintWriter writer = new PrintWriter(new File(folder, "README.md"))) {
            writer.printf("# Project Documentation%n%n%s%n%n![Dependency Graph](%s)%n", aiSummary, diagramPath);
        }
    }
}
