package com.ntros.alg.recursion;

import java.util.ArrayList;
import java.util.List;

public class SubsetsAlgorithms {

  public static List<List<Integer>> subsets(int[] nums, int i) {

    if (i == nums.length) {
      List<List<Integer>> base = new ArrayList<>();
      base.add(new ArrayList<>()); // empty subset
      return base;
    }

    List<List<Integer>> rest = subsets(nums, i + 1);
    List<List<Integer>> result = new ArrayList<>();

    // skip nums[i]
    for (List<Integer> subset : rest) {
      result.add(new ArrayList<>(subset));
    }

    // take nums[i]
    for (List<Integer> subset : rest) {
      List<Integer> newSubset = new ArrayList<>(subset);
      newSubset.add(nums[i]);
      result.add(newSubset);
    }

    return result;
  }


}
