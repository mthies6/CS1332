import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.Queue;
import java.util.Set;

/**
 * Your implementation of various different graph algorithms.
 *
 * @author Mackenzie Thies
 * @userid mthies6
 * @GTID 903678669
 * @version 1.0
 */
public class GraphAlgorithms {

    /**
     * Performs a breadth first search (bfs) on the input graph, starting at
     * the parameterized starting vertex.
     *
     * When exploring a vertex, explore in the order of neighbors returned by
     * the adjacency list. Failure to do so may cause you to lose points.
     *
     * You may import/use java.util.Set, java.util.List, java.util.Queue, and
     * any classes that implement the aforementioned interfaces, as long as they
     * are efficient.
     *
     * The only instance of java.util.Map that you may use is the
     * adjacency list from graph. DO NOT create new instances of Map
     * for BFS (storing the adjacency list in a variable is fine).
     *
     * DO NOT modify the structure of the graph. The graph should be unmodified
     * after this method terminates.
     *
     * @param <T>   the generic typing of the data
     * @param start the vertex to begin the bfs on
     * @param graph the graph to search through
     * @return list of vertices in visited order
     * @throws IllegalArgumentException if any input is null, or if start
     *                                  doesn't exist in the graph
     */
    public static <T> List<Vertex<T>> bfs(Vertex<T> start, Graph<T> graph) {
        if (start == null || graph == null || !(graph.getVertices().contains(start))) {
            throw new IllegalArgumentException("Input cannot be null and must exist");
        }
        List<Vertex<T>> output = new LinkedList<>();
        Set<Vertex<T>> visited = new HashSet<>();
        Queue<Vertex<T>> queue = new LinkedList<>();
        Map<Vertex<T>, List<VertexDistance<T>>> adjList = graph.getAdjList();
        visited.add(start);
        output.add(start);
        queue.add(start);
        while (!(queue.isEmpty())) {
            Vertex<T> v = queue.remove();
            for (VertexDistance<T> a: adjList.get(v)) {
                if (!(visited.contains(a.getVertex()))) {
                    visited.add(a.getVertex());
                    output.add(a.getVertex());
                    queue.add(a.getVertex());
                }
            }
        }
        return output;
    }

    /**
     * Performs a depth first search (dfs) on the input graph, starting at
     * the parameterized starting vertex.
     *
     * When exploring a vertex, explore in the order of neighbors returned by
     * the adjacency list. Failure to do so may cause you to lose points.
     *
     * *NOTE* You MUST implement this method recursively, or else you will lose
     * all points for this method.
     *
     * You may import/use java.util.Set, java.util.List, and
     * any classes that implement the aforementioned interfaces, as long as they
     * are efficient.
     *
     * The only instance of java.util.Map that you may use is the
     * adjacency list from graph. DO NOT create new instances of Map
     * for DFS (storing the adjacency list in a variable is fine).
     *
     * DO NOT modify the structure of the graph. The graph should be unmodified
     * after this method terminates.
     *
     * @param <T>   the generic typing of the data
     * @param start the vertex to begin the dfs on
     * @param graph the graph to search through
     * @return list of vertices in visited order
     * @throws IllegalArgumentException if any input is null, or if start
     *                                  doesn't exist in the graph
     */
    public static <T> List<Vertex<T>> dfs(Vertex<T> start, Graph<T> graph) {
        if (start == null || graph == null || !(graph.getVertices().contains(start))) {
            throw new IllegalArgumentException("Input cannot be null and must exist");
        }
        List<Vertex<T>> output = new LinkedList<>();
        Set<Vertex<T>> visited = new HashSet<>();
        Map<Vertex<T>, List<VertexDistance<T>>> adjList = graph.getAdjList();
        dfsHelper(start, graph, output, visited, adjList);
        return output;
    }

    /**
     * Helper method for dfs algorithm, recursive
     * @param curr current vertex to be dealt with
     * @param graph graph to work within
     * @param output the output data structure
     * @param visited set of vertices that have been worked with
     * @param adjList the adjacent list of all the vertices within the graph
     * @param <T> the generic typing of the data
     */
    private static <T> void dfsHelper(Vertex<T> curr, Graph<T> graph, List<Vertex<T>> output, Set<Vertex<T>> visited,
                                      Map<Vertex<T>, List<VertexDistance<T>>> adjList) {
        output.add(curr);
        visited.add(curr);
        for (VertexDistance<T> a: adjList.get(curr)) {
            if (!(visited.contains(a.getVertex()))) {
                dfsHelper(a.getVertex(), graph, output, visited, adjList);
            }
        }
    }

    /**
     * Finds the single-source shortest distance between the start vertex and
     * all vertices given a weighted graph (you may assume non-negative edge
     * weights).
     *
     * Return a map of the shortest distances such that the key of each entry
     * is a node in the graph and the value for the key is the shortest distance
     * to that node from start, or Integer.MAX_VALUE (representing
     * infinity) if no path exists.
     *
     * You may import/use java.util.PriorityQueue,
     * java.util.Map, and java.util.Set and any class that
     * implements the aforementioned interfaces, as long as your use of it
     * is efficient as possible.
     *
     * You should implement the version of Dijkstra's where you use two
     * termination conditions in conjunction.
     *
     * 1) Check if all of the vertices have been visited.
     * 2) Check if the PQ is empty.
     *
     * DO NOT modify the structure of the graph. The graph should be unmodified
     * after this method terminates.
     *
     * @param <T>   the generic typing of the data
     * @param start the vertex to begin the Dijkstra's on (source)
     * @param graph the graph we are applying Dijkstra's to
     * @return a map of the shortest distances from start to every
     * other node in the graph
     * @throws IllegalArgumentException if any input is null, or if start
     *                                  doesn't exist in the graph.
     */
    public static <T> Map<Vertex<T>, Integer> dijkstras(Vertex<T> start,
                                                        Graph<T> graph) {
        if (start == null || graph == null || !(graph.getVertices().contains(start))) {
            throw new IllegalArgumentException("Input cannot be null and must exist");
        }

        Map<Vertex<T>, Integer> output = new HashMap<>();
        Set<Vertex<T>> visited = new HashSet<>();
        Queue<VertexDistance<T>> pQueue = new PriorityQueue<>();
        Map<Vertex<T>, List<VertexDistance<T>>> adjList = graph.getAdjList();
        for (Vertex<T> v: graph.getVertices()) {
            output.put(v, Integer.MAX_VALUE);
        }

        pQueue.add(new VertexDistance<>(start, 0));
        while (!(pQueue.isEmpty()) && visited.size() != graph.getVertices().size()) {
            VertexDistance<T> v = pQueue.remove();
            if (!(visited.contains(v.getVertex()))) {
                visited.add(v.getVertex());
                output.replace(v.getVertex(), v.getDistance());
                for (VertexDistance<T> u : adjList.get(v.getVertex())) {
                    pQueue.add(new VertexDistance<T>(u.getVertex(), u.getDistance() + v.getDistance()));
                }
            }
        }
        return output;
    }

    /**
     * Runs Prim's algorithm on the given graph and returns the Minimum
     * Spanning Tree (MST) in the form of a set of Edges. If the graph is
     * disconnected and therefore no valid MST exists, return null.
     *
     * You may assume that the passed in graph is undirected. In this framework,
     * this means that if (u, v, 3) is in the graph, then the opposite edge
     * (v, u, 3) will also be in the graph, though as a separate Edge object.
     *
     * The returned set of edges should form an undirected graph. This means
     * that every time you add an edge to your return set, you should add the
     * reverse edge to the set as well. This is for testing purposes. This
     * reverse edge does not need to be the one from the graph itself; you can
     * just make a new edge object representing the reverse edge.
     *
     * You may assume that there will only be one valid MST that can be formed.
     *
     * You should NOT allow self-loops or parallel edges in the MST.
     *
     * You may import/use PriorityQueue, java.util.Set, and any class that 
     * implements the aforementioned interface.
     *
     * DO NOT modify the structure of the graph. The graph should be unmodified
     * after this method terminates.
     *
     * The only instance of java.util.Map that you may use is the
     * adjacency list from graph. DO NOT create new instances of Map
     * for this method (storing the adjacency list in a variable is fine).
     *
     * @param <T> the generic typing of the data
     * @param start the vertex to begin Prims on
     * @param graph the graph we are applying Prims to
     * @return the MST of the graph or null if there is no valid MST
     * @throws IllegalArgumentException if any input is null, or if start
     *                                  doesn't exist in the graph.
     */
    public static <T> Set<Edge<T>> prims(Vertex<T> start, Graph<T> graph) {
        if (start == null || graph == null || !(graph.getVertices().contains(start))) {
            throw new IllegalArgumentException("Input cannot be null and must exist");
        }
        Set<Edge<T>> output = new HashSet<>();
        Set<Vertex<T>> visited = new HashSet<>();
        Queue<Edge<T>> pQueue = new PriorityQueue<>();
        Map<Vertex<T>, List<VertexDistance<T>>> adjList = graph.getAdjList();
        for (VertexDistance<T> e: adjList.get(start)) {
            pQueue.add(new Edge<>(start, e.getVertex(), e.getDistance()));
        }
        visited.add(start);
        while (!(pQueue.isEmpty()) && visited.size() != graph.getVertices().size()) {
            Edge<T> e = pQueue.remove();
            if (!(visited.contains(e.getV()))) {
                visited.add(e.getV());
                output.add(e);
                output.add(new Edge<>(e.getV(), e.getU(), e.getWeight()));
                for (VertexDistance<T> other : adjList.get(e.getV())) {
                    if (!(visited.contains(other.getVertex()))) {
                        pQueue.add(new Edge<>(e.getV(), other.getVertex(), other.getDistance()));
                    }
                }
            }
        }
        if (output.size() == 2 * (graph.getVertices().size() - 1)) {
            return output;
        } else {
            return null;
        }
    }
}