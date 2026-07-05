package com.ntros.alg.array;

import static com.ntros.alg.array.DivideConquerAlgorithms.countInversions;
import static com.ntros.alg.array.DivideConquerAlgorithms.maxSubarray;
import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class DivideConquerAlgorithmsTest {

  @Test
  public void maxSubarrayDCTest() {
    int[] arr;
    arr = new int[]{-2, 1, -3, 4, -1, 2, 1, -5, 4};
    assertEquals(6, maxSubarray(arr, 0, arr.length - 1));

    arr = new int[]{1, 2, 3, 4, 5};
    assertEquals(15, maxSubarray(arr, 0, arr.length - 1));
  }

  @Test
  public void countInversionsTest() {
    int[] arr;
    arr = new int[]{5, 4, 3, 2, 1};
    assertEquals(5, countInversions(arr, 0, arr.length - 1));
  }

}