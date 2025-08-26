package parser;

import graph.DependencyGraph;

import java.nio.file.Path;
import java.util.List;

/**
 * Author - Bhavya Joshi
 * Date - 26/08/2025
 */
public interface CodeParser {
    DependencyGraph parseSources(List<Path> sourceFiles);
}
