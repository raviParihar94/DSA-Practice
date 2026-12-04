package com.beelive.problems.arrays.graph;

import java.util.*;

public class DFS {
    static void dfs(Map<String, List<String>> graph, String node, Set<String> visited) {
        visited.add(node);  // mark as seen
        System.out.print(node + " ");

        for (String neighbour : graph.get(node)) {
            if (!visited.contains(neighbour)) {
                dfs(graph, neighbour, visited);  // go deep first
            }
        }
    }

    public static void main(String[] args) {
        // Graph: A -> B, C | B -> D | C -> D, E
        Map<String, List<String>> graph = new HashMap<>();
        graph.put("A", Arrays.asList("B", "C"));
        graph.put("B", Arrays.asList("D"));
        graph.put("C", Arrays.asList("D", "E"));
        graph.put("D", new ArrayList<>());
        graph.put("E", new ArrayList<>());

        Set<String> visited = new HashSet<>();
        dfs(graph, "A", visited);
        System.out.println();
    }
}
