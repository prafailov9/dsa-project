package com.ntros.alg.recursion;

import java.util.ArrayList;
import java.util.List;

public class TreeRecursionAlgorithms {




  static List<List<Integer>> subsets(int[] arr) {
    List<List<Integer>> subsets = new ArrayList<>();

    dfsSubsets(arr, 0, new ArrayList<>(), subsets);
    return subsets;
  }

  private static void dfsSubsets(int[] arr, int i, List<Integer> currentSubset,
      List<List<Integer>> all) {
    if (i == arr.length) {
      all.add(new ArrayList<>(currentSubset));
      return;
    }
    // yes
    currentSubset.add(arr[i]);
    dfsSubsets(arr, i + 1, currentSubset, all);

    // undo
    currentSubset.removeLast();

    // no
    dfsSubsets(arr, i + 1, currentSubset, all);

  }

}
