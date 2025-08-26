import doc.DocGenerator;
import doc.PlantUMLService;
import doc.ReadmeWriter;
import graph.DependencyGraph;
import parser.CodeParser;
import parser.impl.JavaCodeParser;
import scanner.CodeScanner;
import scanner.impl.JavaCodeScanner;

import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;

/**
 * Author - Bhavya Joshi
 * Date - 26/08/2025
 */
public class Main {

    public static void main(String[] args) throws Exception {
        if (args.length < 2) {
            System.out.println("Usage: java -jar DocProcAI.jar <project_root> <language>");
            System.exit(1);
        }
        Path root = Paths.get(args[0]);
        String lang = args[1].toLowerCase();

        CodeScanner scanner = lang.equalsIgnoreCase("java") ? new JavaCodeScanner() : throwLangError();
        CodeParser parser = lang.equalsIgnoreCase("java") ? new JavaCodeParser() : throwLangError();

        var files = scanner.scanForSourceFiles(root);

        DependencyGraph graph = parser.parseSources(files);
        List<String> umlSources = PlantUMLService.generateUMLSources(graph);

        String activityDiagram = umlSources.get(0);
        String sequenceDiagram = umlSources.get(1);

        PlantUMLService.generateImageFromPumlSource(activityDiagram, root + "/activity_diagram.png");
        PlantUMLService.generateImageFromPumlSource(sequenceDiagram,root + "/sequence_diagram.png");

        String aiSummary = DocGenerator.generateReadmeSummary(graph);

        ReadmeWriter.writeReadme(root.toString(), aiSummary, "activity_diagram.png");

        System.out.println("README.md and dependency graph generated.");
    }

    private static <T> T throwLangError() {
        throw new IllegalArgumentException("Unsupported language");
    }
}
