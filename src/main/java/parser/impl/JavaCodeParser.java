package parser.impl;


import com.github.javaparser.JavaParser;
import com.github.javaparser.ast.CompilationUnit;
import com.github.javaparser.ast.body.ClassOrInterfaceDeclaration;
import com.github.javaparser.ast.expr.MethodCallExpr;
import com.github.javaparser.ast.visitor.VoidVisitorAdapter;
import graph.DependencyGraph;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import parser.CodeParser;

import java.io.*;
import java.nio.file.Path;
import java.util.*;

public class JavaCodeParser implements CodeParser {
    private static final Logger logger = LoggerFactory.getLogger(JavaCodeParser.class);

    @Override
    public DependencyGraph parseSources(List<Path> javaFiles) {
        logger.info("Generating Dependency Graph for Project directory ...");
        DependencyGraph graph = new DependencyGraph();
        JavaParser parser = new JavaParser();
        for (Path filePath : javaFiles) {
            try {
                CompilationUnit cu = parser.parse(filePath).getResult().orElse(null);
                if (cu != null) {
                    //Visit this class and populate graph
                    cu.accept(new ClassVisitor(graph), null);
                }
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
        logger.info("Dependency Graph generated ...");
        return graph;
    }

    private static class ClassVisitor extends VoidVisitorAdapter<Void> {
        private final DependencyGraph graph;

        ClassVisitor(DependencyGraph graph) {
            this.graph = graph;
        }

        @Override
        public void visit(ClassOrInterfaceDeclaration cid, Void arg) {
            //Populate graph with classes and methods prior to visitor
            String className = cid.getNameAsString();
            graph.addClass(className);
            cid.getMethods().forEach(method -> {
                String methodName = method.getNameAsString();
                graph.addMethod(className, methodName);
                method.accept(new MethodCallVisitor(className, methodName, graph), null);
            });
            super.visit(cid, arg);
        }
    }

    private static class MethodCallVisitor extends VoidVisitorAdapter<Void> {
        private final String className;
        private final String methodName;
        private final DependencyGraph graph;

        MethodCallVisitor(String className, String methodName, DependencyGraph graph) {
            this.className = className; this.methodName = methodName; this.graph = graph;
        }

        @Override
        public void visit(MethodCallExpr mce, Void arg) {
            String calledMethod = mce.getNameAsString();
            graph.addMethodCall(className, methodName, calledMethod);
            super.visit(mce, arg);
        }
    }
}
