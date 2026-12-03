package com.beelive.problems.arrays.graph;

import java.util.*;

//Breadth First Search
public class BFS {
    /*BFS (Breadth First Search) ek graph ya grid ko level by level explore karne ka tarika hai. Pehle paas wale nodes, phir unke paas wale.

Simple example

Paani mein patthar fenko, ripples (lehrein) start point se bahar ki taraf failti hain
BFS bhi aise hi chalta hai

Kaise kaam karta hai

Queue use hota hai (line jaisa: jo pehle aaya, wo pehle nikla)
Step	Kya karna hai
1	Start node ko queue mein daalo, visited mark karo
2	Queue se ek node nikalo
3	Uske saare unvisited neighbours queue mein daalo, visited mark karo
4	Queue khaali hone tak step 2 aur 3 repeat karo*/

    static void bfs(Map<String, List<String>> graph, String start) {
        Queue<String> queue = new LinkedList<>();
        Set<String> visited = new HashSet<>();

        queue.add(start);
        visited.add(start);  // mark when added, so we never add twice

        while (!queue.isEmpty()) {
            String node = queue.poll();  // take from the front
            System.out.print(node + " ");

            for (String neighbour : graph.get(node)) {
                if (!visited.contains(neighbour)) {
                    visited.add(neighbour);
                    queue.add(neighbour);  // add at the back
                }
            }
        }
        System.out.println();
    }
    public static void main(String[] args) {
        // Graph: A -> B, C | B -> D | C -> D, E
        Map<String, List<String>> graph = new HashMap<>();
        graph.put("A", Arrays.asList("B", "C"));
        graph.put("B", Arrays.asList("D"));
        graph.put("C", Arrays.asList("D", "E"));
        graph.put("D", new ArrayList<>());
        graph.put("E", new ArrayList<>());

        bfs(graph, "A");
    }
}
