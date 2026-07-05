package com.ntros.alg.array;

public class DivideConquerAlgorithms {

  static int binarySearch(int[] arr, int x) {
    return binarySearch(arr, x, 0, arr.length - 1);
  }

  private static int binarySearch(int[] arr, int x, int low, int high) {
    // no search space left
    if (low > high) {
      return -1;
    }

    // overflow-safe mid. if low and high are lager ints, their sum can exceed INTEGER.MAX_VALUE
    // if exceeds -> values overflows to negatives -> idx out of bounds or infinite rec.
    // -> calc distance between indices first: distance = high - low.
    // -> distance is always smaller than array length: 0 <= distance <= arr.length
    // -> mid = low - half of distance: distance/2
    int distance = high - low;
    int mid = low + distance / 2;
    if (arr[mid] == x) {
      return mid;
    }
    if (arr[mid] > x) {
      // search left subarray
      return binarySearch(arr, x, low, mid - 1);
    }

    // search right subarray
    return binarySearch(arr, x, mid + 1, high);
  }

  static int findMax(int[] arr, int i) {
    if (i == arr.length - 1) {
      return arr[i];
    }

    return Math.max(arr[i], findMax(arr, i + 1));
  }

  static int findMax(int[] arr, int low, int high) {
    // when indices meet, end of rec
    if (low == high) {
      return arr[low];
    }

    int mid = low + (high - low) / 2;

    // include min in one subproblem so its not skipped
    int leftHalf = findMax(arr, low, mid);
    int rightHalf = findMax(arr, mid + 1, high);
    return Math.max(leftHalf, rightHalf);
  }

  /**
   * Problem: Given an array of integers (can include negatives), find the contiguous subarray which
   * has the largest sum and return that sum.
   * Example 1:
   * Input:  [-2, 1, -3, 4, -1, 2, 1, -5, 4]
   * Output: 6
   * Explanation: subarray [4, -1, 2, 1] has the largest sum = 6
   * Example 2:
   * Input:  [-1, -2, -3]
   * Output: -1   ← must pick at least one element
   * Example 3:
   * Input:  [1, 2, 3, 4, 5]
   * Output: 15   ← entire array
   */
  static int maxSubarray(int[] arr, int low, int high) {
    if (low >= high) {
      return arr[low];
    }
    int mid = low + (high - low) / 2;
    int sumLeft = maxSubarray(arr, low, mid - 1);
    int sumRight = maxSubarray(arr, mid + 1, high);

    // find mid
    int sumMid = findCrossingMaxSum(arr, mid, low, high);
    // return max of all three current sums
    return Math.max(Math.max(sumLeft, sumRight), sumMid);
  }

  static int findCrossingMaxSum(int[] arr, int mid, int low, int high) {
    // expand left from mid to low [low <- mid], find maxLeft
    int maxLeft = Integer.MIN_VALUE;
    int running = 0;
    for (int i = mid; i >= low; i--) {
      running += arr[i];
      maxLeft = Math.max(maxLeft, running);  // <- track best, don't just sum
    }
    // expand right from mid to high [(mid + 1) -> high], find maxRight
    int maxRight = Integer.MIN_VALUE;
    running = 0;
    for (int i = mid + 1; i <= high; i++) {
      running += arr[i];
      maxRight = Math.max(maxRight, running);
    }
    return maxLeft + maxRight;
  }

  /**
   * Problem: Given an array of integers, count the number of inversions in it. An inversion is a
   * pair of indices (i, j) such that i < j but arr[i] > arr[j].
   * Example 1:
   * Input:  [2, 4, 1, 3, 5]
   * Output: 3
   * Explanation: (2,1), (4,1), (4,3) are the 3 inversions
   * Example 2:
   * Input:  [5, 4, 3, 2, 1]
   * Output: 10   ← fully reversed array has maximum inversions
   * Example 3:
   * Input:  [1, 2, 3, 4, 5]
   * Output: 0    ← already sorted, no inversions
   */
  public static long countInversions(int[] arr, int i, int j) {
    if (i == j) {
      return 0;
    }
    return isInverted(arr, i, j)
        ? 1 + countInversions(arr, i + 1, j - 1)
        : countInversions(arr, i + 1, j - 1);
  }

  // inversion is a case where indices i and j have the following relationship:
  // 1. i > j AND arr[i] < arr[j]
  // 2. i < j AND arr[i] > arr[j]
  private static boolean isInverted(int[] arr, int i, int j) {
    return (i > j && arr[i] < arr[j]) || (i < j && arr[i] > arr[j]);
  }

}
