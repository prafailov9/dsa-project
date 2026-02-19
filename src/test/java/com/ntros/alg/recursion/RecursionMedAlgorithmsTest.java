package com.ntros.alg.recursion;

import static com.ntros.alg.recursion.RecursionMedAlgorithms.allIndices;
import static com.ntros.alg.recursion.RecursionMedAlgorithms.combinationSum;
import static com.ntros.alg.recursion.RecursionMedAlgorithms.isSorted;
import static com.ntros.alg.recursion.RecursionMedAlgorithms.permutations;
import static com.ntros.alg.recursion.RecursionMedAlgorithms.subsequences;
import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

class RecursionMedAlgorithmsTest {

  @Test
  public void isSortedTest() {
    assertTrue(isSorted(new int[]{1, 2, 3}));
    assertFalse(isSorted(new int[]{1, 3, 1}));
  }

  @Test
  public void allIndicesTest() {

    // on unwind collect
    assertEquals(List.of(0, 1, 2), allIndices(new int[]{1, 1, 1, 5, 5}, 0, 1));

    // collect on top-down
    assertEquals(List.of(0, 1, 2), allIndices(new int[]{1, 1, 1, 5, 5}, 0, 1, new ArrayList<>()));
  }

  @Test
  public void subsequencesTest() {
    var expected = List.of("", "a", "b", "c", "ab", "ac", "bc", "abc");
    var actual = subsequences("abc");
    assertEquals(expected.size(), actual.size());
    assertTrue(expected.containsAll(actual));
    assertTrue(actual.containsAll(expected));
  }

  @Test
  public void permsTest() {
    var actual = permutations("abc");
    var expected = List.of("abc", "acb", "bac", "bca", "cab", "cba");

    assertEquals(expected.size(), actual.size());
    assertTrue(expected.containsAll(actual));
    assertTrue(actual.containsAll(expected));
  }

  @Test
  public void combinationSumTest() {
    var res = combinationSum(new int[] {2, 3, 6, 7}, 7);

  }


}