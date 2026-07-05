package com.ntros;

import com.ntros.alg.queue.LinkedQueue;
import com.ntros.alg.queue.Queue;
import java.util.ArrayList;
import java.util.List;

/**
 * Hello world!
 *
 */
public class App {

  static double power(double x, double y) {
    double product = 1;
    while (y >= 1) {
      product *= x;
      y--;
    }
    return product;
  }

  // rec
  static double pow(double x, double y) {
    if (y == 1) {
      return x;
    }
    return x * pow(x, y - 1);
  }

  static void pow(long x, long y, List<Long> res) {
    if (y == 1) {
      res.add(x);
      return;
    }
    pow(x, y - 1, res);
    res.add(x * res.getLast());
  }

  static void pow(long x, long y, Queue<PowerResult> res) throws InterruptedException {
    if (y == 1) {
      res.put(new PowerResult(x, String.format("x^%s", y)));
      return;
    }
    pow(x, y - 1, res);
    res.put(new PowerResult(x * res.element().value, String.format("x^%s", y)));
  }

  static int[] mergeSort(int[] arr) {
    int n = arr.length;
    if (n <= 1) {
      return arr;
    }

    // determine mid
    int mid = n / 2;
    int[] left = new int[mid];
    int[] right = new int[n - mid];
    System.arraycopy(arr, 0, left, 0, mid);
    System.arraycopy(arr, mid, right, 0, n - mid);

    return merge(mergeSort(left), mergeSort(right));
  }

  private static int[] merge(int[] left, int[] right) {
    int maxLen = left.length + right.length;
    int[] merged = new int[maxLen];

    int l = 0, r = 0, m = 0;

    while (l < left.length && r < right.length) {
      if (right[r] > left[l]) {
        merged[m++] = left[l++];
      } else {
        merged[m++] = right[r++];
      }
    }

    // append right if not empty
    if (l == left.length) {
      while (m < maxLen) {
        merged[m++] = right[r++];
      }

    }
    // append left if not empty
    if (r == right.length) {
      while (m < maxLen) {
        merged[m++] = left[l++];
      }
    }

    return merged;
  }


  public static void main(String[] args) throws InterruptedException {
//    Queue<PowerResult> resultQueue = new LinkedQueue<>();
//    pow(2, 100, resultQueue);
//
//    System.out.println(resultQueue.toList());

    int[] res = mergeSort(new int[]{1, 6, 8, 2, 3, 9});
    for (int re : res) {
      System.out.printf("%s\n", re);
    }

  }

  private record PowerResult(long value, String expr) {

    @Override
    public String toString() {
      return String.format("[%s = %s]", expr, value);
    }

  }

}
