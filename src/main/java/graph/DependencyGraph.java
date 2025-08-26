package graph;

import java.util.*;

/**
 * Author - Bhavya Joshi
 * Date - 26/08/2025
 */
public class DependencyGraph {

    public static class Node {
        public String className;
        public String methodName;
        public Node(String c, String m) {
            className = c;
            methodName = m;
        }
        @Override
        public String toString() {
            return className + "::" + methodName;
        }
        @Override
        public int hashCode() {
            return toString().hashCode();
        }
        @Override
        public boolean equals(Object o) {
            return o instanceof Node && this.toString().equals(o.toString());
        }
    }

    private final Set<String> classes = new HashSet<>();
    private final Set<Node> methods = new HashSet<>();
    private final Map<Node, Set<Node>> methodCalls = new HashMap<>();

    public void addClass(String className) {
        classes.add(className);
    }
    public void addMethod(String className, String methodName) {
        methods.add(new Node(className, methodName));
    }
    public void addMethodCall(String className, String methodName, String calledMethod) {
        Node caller = new Node(className, methodName);
        Node callee = methods.stream().filter(m -> m.methodName.equals(calledMethod)).findFirst()
                .orElse(new Node("External", calledMethod));
        methodCalls.computeIfAbsent(caller, k -> new HashSet<>()).add(callee);
    }
    public Set<String> getClasses() { return classes; }
    public Set<Node> getMethods() { return methods; }
    public Map<Node, Set<Node>> getMethodCalls() { return methodCalls; }
}
