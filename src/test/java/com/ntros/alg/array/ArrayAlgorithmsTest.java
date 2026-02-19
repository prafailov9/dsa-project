package com.ntros.alg.array;

import static com.ntros.alg.array.ArrayAlgorithms.twoSum;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

class ArrayAlgorithmsTest {

  @Test
  public void twoSumTest() {
    int[] res = twoSum(new int[]{2, 11, 7, 15}, 9);
    Assertions.assertEquals(0, res[0]);
    Assertions.assertEquals(2, res[1]);
  }

}