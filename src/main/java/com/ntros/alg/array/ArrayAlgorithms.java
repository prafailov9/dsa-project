package com.ntros.alg.array;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class ArrayAlgorithms {


  /**
   * Given an array of integers and a target, return the
   * indices of two numbers that add up to the target.
   * Each input has exactly one solution.
   * You may not use the same element twice.
   * a = [2,7,11,15], x = 9
   */
  public static int[] twoSum(int[] arr, int x) {
    Map<Integer, Integer> map = new HashMap<>();

    for (int i = 0; i < arr.length; i++) {
      if (map.containsKey(x - arr[i])) {
        return new int[]{map.get(x - arr[i]), i};
      }
      map.put(arr[i], i);
    }

    return new int[]{};
  }

  public static boolean containsDuplicate(int[] arr) {
    var set = new HashSet<>();
    for (int i : arr) {
      if (set.contains(i)) {
        return true;
      }
      set.add(i);
    }
    return false;
  }

  /**
   * ["eat","tea","tan","ate","nat","bat"]
   * Output:
   * [
   * ["eat","tea","ate"],
   * ["tan","nat"],
   * ["bat"]
   * ]
   */
  public static List<List<String>> groupAnagrams(String[] strs) {
    return new ArrayList<>();
  }


}