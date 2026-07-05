package com.ntros.alg.graph;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class ResourceGraph {

  // adjacency list: resource -> set of resources it "leads to" (held while waiting for)
  private final Map<Integer, Set<Integer>> waitGraph = new HashMap<>();

  // register that a thread holds 'from' and is waiting for 'to'
  public synchronized void addWait(int from, int to) {
    waitGraph.computeIfAbsent(from, k -> new HashSet<>()).add(to);
  }

  public synchronized void removeWait(int from, int to) {
    waitGraph.getOrDefault(from, Set.of()).remove(to);
  }

  // cycle detection via DFS — if a cycle exists, deadlock is possible
  public synchronized boolean hasCycle() {
    Set<Integer> visited = new HashSet<>();
    Set<Integer> inStack = new HashSet<>();
    for (Integer node : waitGraph.keySet()) {
      if (dfs(node, visited, inStack)) {
        return true;
      }
    }
    return false;
  }

//  public synchronized Pair<Integer, Integer> getConflictNode() {
//    Set<Integer> visited = new HashSet<>();
//    Set<Integer> inStack = new HashSet<>();
//    for (Integer node : waitGraph.keySet()) {
//      int neighbor = dfsGetConflict(node, visited, inStack);
//      if (neighbor != -1) {
//        return node;
//      }
//    }
//    return -1;
//  }

  private Integer dfsGetConflict(int node, Set<Integer> visited, Set<Integer> inStack) {
    if (inStack.contains(node)) {
      return node;  // back edge = cycle
    }
    if (visited.contains(node)) {
      return -1;
    }
    visited.add(node);
    inStack.add(node);
    for (Integer neighbor : waitGraph.getOrDefault(node, Set.of())) {
      if (dfs(neighbor, visited, inStack)) {
        return neighbor;
      }
    }
    inStack.remove(node);
    return -1;
  }

  private boolean dfs(int node, Set<Integer> visited, Set<Integer> inStack) {
    if (inStack.contains(node)) {
      return true;  // back edge = cycle
    }
    if (visited.contains(node)) {
      return false;
    }
    visited.add(node);
    inStack.add(node);
    for (Integer neighbor : waitGraph.getOrDefault(node, Set.of())) {
      if (dfs(neighbor, visited, inStack)) {
        return true;
      }
    }
    inStack.remove(node);
    return false;
  }


  public static void main(String[] args) {
    ResourceGraph graph = new ResourceGraph();
    graph.addWait(0, 1);
    graph.addWait(1, 2);
    graph.addWait(2, 3);
    graph.addWait(3, 4);
    graph.addWait(0, 4);

//    int conflictNode = graph.getConflictNode();
//    graph.removeWait();
//    if (graph.hasCycle())
//
  }

}