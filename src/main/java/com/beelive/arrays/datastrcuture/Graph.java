package com.beelive.arrays.datastrcuture;

import java.util.*;

public class Graph <T>{


    private final Map<T, List<T>> adjList = new HashMap<>();
    private final boolean isDirected;

    public Graph(boolean isDirected) {
        this.isDirected = isDirected;
    }

    // Add a vertex to the graph
    public void addVertex(T vertex) {
        adjList.putIfAbsent(vertex, new ArrayList<>());
    }

    // Add an edge between source and destination
    public void addEdge(T source, T destination) {
        addVertex(source);
        addVertex(destination);
        adjList.get(source).add(destination);

        if (!isDirected) {
            adjList.get(destination).add(source);
        }
    }

    public void printGraph(){
        for(Map.Entry<T, List<T>> entry : adjList.entrySet()){
            System.out.println(entry.getKey()+ "  --->  " + entry.getValue());
        }
    }

    public List<T> bfs(T start){
        List<T> visitedOrder = new ArrayList<>();

        if( ! adjList.containsKey(start) )return visitedOrder;

        Set<T> visited = new HashSet<>();
        Queue<T> queue = new LinkedList<>();

        visited.add(start);
        queue.offer(start);

        while (!queue.isEmpty()){
            T current = queue.poll();
            visitedOrder.add(current);
            for(T neighbor : adjList.get(current)){
                if(!visited.contains(neighbor)){
                    visited.add(neighbor);
                    queue.offer(neighbor);

                }
            }
        }
        return visitedOrder;
    }


    public static void main(String[] args) {
        Graph<Integer> graph= new Graph<>(false) ;
        graph.addEdge(1,2);
        graph.addEdge(2,3);
        graph.addEdge(1,4);
        graph.addEdge(3,4);
        //graph.addEdge(1,4);

        //graph.printGraph();

        for (Integer bf : graph.bfs(1)) {
            System.out.println(bf);
        }


    }


}
