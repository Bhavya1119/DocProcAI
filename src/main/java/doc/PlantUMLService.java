package doc;

import graph.DependencyGraph;
import net.sourceforge.plantuml.SourceStringReader;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.*;

public class PlantUMLService {

    public static List<String> generateUMLSources(DependencyGraph graph){
        List<String> umlSources = new LinkedList<>();
        umlSources.add(generatePlantUmlActivitySource(graph));
        umlSources.add(generatePlantUmlSequenceSource(graph));
        return umlSources;
    }

    public static String generatePlantUmlSequenceSource(DependencyGraph graph) {
        StringBuilder sb = new StringBuilder();
        sb.append("@startuml\n");
        for (var entry : graph.getMethodCalls().entrySet()) {
            DependencyGraph.Node caller = entry.getKey();
            for (DependencyGraph.Node callee : entry.getValue()) {
                sb.append("\"").append(caller).append("\" --> \"").append(callee).append("\"\n");
            }
        }
        sb.append("@enduml\n");
        return sb.toString();
    }


    public static String generatePlantUmlActivitySource(DependencyGraph graph) {
        StringBuilder sb = new StringBuilder();
        sb.append("@startuml\n");
        sb.append("start\n");

        Set<String> visited = new HashSet<>();
        for (var entry : graph.getMethodCalls().entrySet()) {
            DependencyGraph.Node caller = entry.getKey();
            if (!visited.contains(caller.toString())) {
                sb.append(":").append(caller.toString().replace(':', '_')).append(";\n");
                visited.add(caller.toString());
            }
            for (DependencyGraph.Node callee : entry.getValue()) {
                if (!visited.contains(callee.toString())) {
                    sb.append(":").append(callee.toString().replace(':', '_')).append(";\n");
                    visited.add(callee.toString());
                }
            }
        }

        sb.append("stop\n");
        sb.append("@enduml\n");
        return sb.toString();
    }


    // Optionally write the PUML file to disk
    public static void writePumlFile(String pumlSource, String pumlFilePath) throws IOException {
        try (var writer = new java.io.PrintWriter(pumlFilePath)) {
            writer.write(pumlSource);
        }
    }

    // Generate PNG image from PlantUML source string
    public static void generateImageFromPumlSource(String pumlSource, String outputFilePath) throws IOException {
        try (OutputStream os = new FileOutputStream(outputFilePath)) {
            SourceStringReader reader = new SourceStringReader(pumlSource);
            reader.generateImage(os);
        }
    }
}
