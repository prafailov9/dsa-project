package com.ntros.alg.recursion;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class RecursionMedAlgorithms {

//  static int binarySearch(int[] arr, int left, int right, int target) {
//
//  }

  public static boolean isSorted(int[] arr) {
    return isSorted(arr, 1);
  }

  static private boolean isSorted(int[] arr, int i) {
    if (i == arr.length) {
      return true;
    }
    return arr[i - 1] <= arr[i] && isSorted(arr, i + 1);
  }

  static int firstIndex(int[] arr, int i, int target) {
    if (i == arr.length) {
      return -1;
    }
    return target == arr[i] ? i : firstIndex(arr, i + 1, target);
  }

  static int lastIndex(int[] arr, int i, int target) {
    if (i == arr.length) {
      return -1;
    }

    int n = lastIndex(arr, i + 1, target);
    return n != -1 ? n : arr[i] == target ? i : -1;
  }

  static List<Integer> allIndices(int[] arr, int i, int target) {
    if (i == arr.length) {
      return new ArrayList<>();
    }
    List<Integer> indices = allIndices(arr, i + 1, target);

    if (target == arr[i]) {
      // ASC order
      indices.addFirst(i);
      // DESC order
//      indices.add(i);
    }
    return indices;
  }

  static List<Integer> allIndices(int[] arr, int i, int target, List<Integer> indices) {
    if (i == arr.length) {
      return indices;
    }
    if (target == arr[i]) {
      indices.add(i);
    }
    return allIndices(arr, i + 1, target, indices);
  }

  static List<String> subsequences(String s) {
    List<String> res = new ArrayList<>();
    subsequences(s, 0, "", res);
    return res;
  }

  private static void subsequences(String s, int i, String current, List<String> result) {
    if (i == s.length()) {
      result.add(current);
      return;
    }

    subsequences(s, i + 1, current + s.charAt(i), result);
    subsequences(s, i + 1, current, result);
  }

  /**
   * Generate All Subsets
   * You are given an integer array nums containing unique elements.
   * Return all possible subsets (the power set) of nums.
   * The solution set must not contain duplicate subsets.
   * You may return the subsets in any order.
   */
  static List<List<Integer>> subsets(int[] arr) {
    List<List<Integer>> all = new ArrayList<>();
    subsetsDfs(arr, 0, new ArrayList<>(), all);
    return all;
  }


  static void subsetsDfs(int[] arr, int i, List<Integer> current, List<List<Integer>> all) {
    if (i == arr.length) {
      // write end branch
      all.add(new ArrayList<>(current));
      return;
    }
    Integer v = arr[i];
    // yes
    current.add(v);
    subsetsDfs(arr, i + 1, current, all);

    // backtrack
    current.removeLast();
    // no
    subsetsDfs(arr, i + 1, current, all);
  }

  public static List<String> permutations(String s) {
    List<String> perms = new ArrayList<>();

    permsDfs(s, "", perms);
    return perms;
  }

  private static void permsDfs(String s, String current, List<String> perms) {
    if (s.isEmpty()) {
      perms.add(current);
      return;
    }

    for (int i = 0; i < s.length(); i++) {
      String remaining = s.substring(0, i) + s.substring(i + 1);
      permsDfs(remaining, current + s.charAt(i), perms);
    }
  }


  static List<List<Integer>> permute(int[] nums) {
    List<List<Integer>> result = new ArrayList<>();
    permuteDfs(nums, new boolean[nums.length], new ArrayList<>(), result);
    return result;

  }

  /**
   * Time:  O(n · n!)
   * Space: O(n)
   */
  private static void permuteDfs(int[] nums, boolean[] used, List<Integer> current,
      List<List<Integer>> result) {

    if (current.size() == nums.length) {
      result.add(new ArrayList<>(current));
      return;
    }

    for (int i = 0; i < nums.length; i++) {
      if (!used[i]) {
        used[i] = true;
        current.add(nums[i]);
        permuteDfs(nums, used, current, result);
        used[i] = false;
        current.removeLast();
      }
    }
  }

  public static List<List<Integer>> nQueens(int n) {
    List<List<Integer>> ans = new ArrayList<>();
    queensDfs(n, 0, new ArrayList<>(), ans, new HashSet<>(), new HashSet<>(), new HashSet<>());
    return ans;
  }

  private static void queensDfs(int n, int i, List<Integer> place, List<List<Integer>> ans,
      Set<Integer> cols, Set<Integer> dg, Set<Integer> adg) {
    if (i == n) {
      ans.add(new ArrayList<>(place));
      return;
    }
    for (int j = 0; j < n; j++) {
      if (!cols.contains(j) && !dg.contains(i + j) && !adg.contains(i - j)) {
        place.add(j);
        cols.add(j);
        dg.add(i + j);
        adg.add(i - j);

        queensDfs(n, i + 1, place, ans, cols, dg, adg);

        place.removeLast();
        cols.remove(j);
        dg.remove(i + j);
        adg.remove(i - j);
      }
    }
  }

  /**
   * counting approach
   */
  private static int queensDfs(int n, int i, Set<Integer> cols, Set<Integer> dg, Set<Integer> adg) {
    if (i == n) {
      return 1;
    }
    int count = 0;

    for (int j = 0; j < n; j++) {
      if (!cols.contains(j) && !dg.contains(i + j) && !adg.contains(i - j)) {
        cols.add(j);
        dg.add(i + j);
        adg.add(i - j);

        count += queensDfs(n, i + 1, cols, dg, adg);

        cols.remove(j);
        dg.remove(i + j);
        adg.remove(i - j);
      }
    }
    return count;
  }

  public static int bitsNQueens(int n) {
    return dfs(n, 0, 0, 0);
  }

  private static int dfs(int n, int cols, int diag, int anti) {
    // all columns filled → placed N queens
    if (cols == (1 << n) - 1) {
      return 1;
    }
    int count = 0;

    // positions available this row
    int available = ((1 << n) - 1) & ~(cols | diag | anti);
    while (available != 0) {
      // pick rightmost 1 bit
      int bit = available & -available;
      // remove that bit from available
      available -= bit;
      count += dfs(n, cols | bit, (diag | bit) << 1, (anti | bit) >> 1);
    }
    return count;
  }

  /**
   * You are given:
   * an array of distinct positive integers nums
   * a target integer target
   * Return all combinations where:
   * numbers can be reused unlimited times
   * sum of chosen numbers == target
   * Order inside a combination does not matter.
   * No duplicate combinations.
   * <p>
   * nums = [2,3,6,7], target = 7
   */
  public static List<List<Integer>> combinationSum(int[] nums, int x) {
    List<List<Integer>> res = new ArrayList<>();

    csDfs(nums, x, 0, new ArrayList<>(), res);
    return res;
  }

  private static void csDfs(int[] nums, int x, int i, List<Integer> current,
      List<List<Integer>> res) {
    if (x == 0) {
      res.add(new ArrayList<>(current));
      return;
    }
    if (x < 0 || i == nums.length) {
      return;
    }

    // starting from current index to avoid duplicate results
    for (int j = i; j < nums.length; j++) {
      // picking the same number if valid
      current.add(nums[j]);
      csDfs(nums, x - nums[j], j, current, res);
      current.removeLast();
    }
  }

  // in-place mod
  public static void solveSudoku(char[][] board) {

  }

  /**
   * [
   * ["5","3",".",".","7",".",".",".","."],
   * ["6",".",".","1","9","5",".",".","."],
   * [".","9","8",".",".",".",".","6","."],
   * <p>
   * ["8",".",".",".","6",".",".",".","3"],
   * ["4",".",".","8",".","3",".",".","1"],
   * ["7",".",".",".","2",".",".",".","6"],
   * <p>
   * [".","6",".",".",".",".","2","8","."],
   * [".",".",".","4","1","9",".",".","5"],
   * [".",".",".",".","8",".",".","7","9"]
   * ]
   */
  private static void sudokuDfs(char[][] board) {

  }

//  int climbStairs(int n)
//  int coinChangeWays(int[] coins, int i, int amount)
//  void generateParentheses(int open, int close, String current, List<String> result)
//  void phoneCombos(String digits, int i, String current, List<String> result)
//  void hanoi(int n, char from, char to, char aux)
//  ListNode reverse(ListNode head)
//  ListNode merge(ListNode a, ListNode b)
//  void flatten(List<NestedInteger> list, List<Integer> result)

}
