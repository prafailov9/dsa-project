package com.ntros.alg.recursion;

public class RecursionStandardAlgorithms {


  /**
   * arr = [1, 2, 3, 4, 5], N = 5
   * sum(5) -> 0
   * sum(4) -> 5 + 0 = 5
   * sum(3) -> 4 + 5 = 9
   * sum(2) -> 3 + 9 = 12
   * sum(1) -> 2 + 12 = 14
   * sum(0) -> 1 + 14 = 15
   */
  static int arraySum(int[] arr, int i) {
    if (i == arr.length) {
      return 0;
    }
    return arr[i] + arraySum(arr, i + 1);
  }


  /**
   * [-1, -2, -3, 12, 5]
   * N = 5
   * max(5) -> min_val
   * max(4) -> 5 > min_val = 5
   * max(3) -> 12 > 5 = 12
   * max(2) -> -3 < 12 = 12
   * max(1) -> -2 < 12 = 12
   * max(0) -> -1 < 12 = 12
   */
  static int arrayMax(int[] arr, int i) {
    if (i == arr.length) {
      return Integer.MIN_VALUE;
    }

    return Math.max(arr[i], arrayMax(arr, i + 1));
  }

  /**
   * arr = [1, 9, 5, 9, 9],  x = 9
   * N = 5
   * count(5) -> 0
   * count(4) -> 1 + count(5) = 1
   * count(3) -> 1 + count(4) = 2
   * count(2) -> count(3) = 2
   * count(1) -> 1 + count(2) = 3
   * count(0) -> count(1) = 3
   */
  static int count(int[] arr, int i, int target) {
    if (i == arr.length) {
      return 0;
    }

    return arr[i] == target ? 1 + count(arr, i + 1, target) : count(arr, i + 1, target);
  }

  static void printForward(int[] arr, int i) {
    if (i == arr.length) {
      return;
    }
    System.out.printf("%s\n", arr[i]);
    printForward(arr, i + 1);
  }

  static void printBackward(int[] arr, int i) {
    if (i == arr.length) {
      return;
    }
    printBackward(arr, i + 1);
    System.out.printf("%s\n", arr[i]);
  }


  /**
   * N = 5;
   * f(0) -> 1
   * f(1) -> 1 * 1 = 1
   * f(2) -> 2 * 1 = 2
   * f(3) -> 3 * 2 = 6
   * f(4) -> 4 * 6 = 24
   * f(5) -> 5 * 24 = 120
   */
  static long factorial(int n) {
    if (n == 0) {
      return 1;
    }
    return n * factorial(n - 1);
  }


  /**
   * N = 5
   */
  static int fib(int n) {
    if (n <= 2) {
      return 1;
    }

    return fib(n - 1) + fib(n - 2);
  }

  static long power(int x, int n) {
    if (n == 0) {
      return 1;
    }

    return x * power(x, n - 1);
  }

  static boolean isPalindrome(String s, int left, int right) {
    if (left >= right) {
      return true;
    }
    if (s.charAt(left) != s.charAt(right)) {
      return false;
    }
    return isPalindrome(s, left + 1, right - 1);
  }

  static String reverse(String s) {
    if (s.isEmpty()) {
      return "";
    }

    return reverse(s.substring(1)) + s.charAt(0);
  }

  static int sumDigits(int n) {
    if (n == 0) {
      return 0;
    }
    return (n % 10) + sumDigits(n / 10);
  }

  static int countDigits(int n) {
    if (n == 0) {
      return 0;
    }
    return 1 + countDigits(n / 10);
  }

  static int productDigits(int n) {
    if (n == 0) {
      return 1;
    }
    return (n % 10) * productDigits(n / 10);
  }

  public static int[] mergeSort(int[] arr) {
    int n = arr.length;
    if (n <= 1) {
      return arr;
    }

    // determine split
    int mid = n / 2;
    int[] left = new int[mid];
    int[] right = new int[n - mid];
    // populate arrays
    System.arraycopy(arr, 0, left, 0, mid);
    System.arraycopy(arr, mid, right, 0, n - mid);

    return merge(mergeSort(left), mergeSort(right));
  }

  private static int[] merge(int[] left, int[] right) {
    // combine
    int maxLen = left.length + right.length;
    int[] merged = new int[maxLen];
    int i = 0;
    int j = 0;
    int k = 0;

    while (i < left.length && j < right.length) {
      if (left[i] < right[j]) {
        merged[k++] = left[i++];
      } else {
        merged[k++] = right[j++];
      }
    }

    if (i == left.length) {
      while (k < maxLen) {
        merged[k++] = right[j++];
      }
    }
    if (j == right.length) {
      while (k < maxLen) {
        merged[k++] = left[i++];
      }
    }

    return merged;
  }

}
