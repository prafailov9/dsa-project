package com.ntros.alg.recursion;

import static com.ntros.alg.recursion.RecursionStandardAlgorithms.arrayMax;
import static com.ntros.alg.recursion.RecursionStandardAlgorithms.arraySum;
import static com.ntros.alg.recursion.RecursionStandardAlgorithms.count;
import static com.ntros.alg.recursion.RecursionStandardAlgorithms.factorial;
import static com.ntros.alg.recursion.RecursionStandardAlgorithms.fib;
import static com.ntros.alg.recursion.RecursionStandardAlgorithms.isPalindrome;
import static com.ntros.alg.recursion.RecursionStandardAlgorithms.power;
import static com.ntros.alg.recursion.RecursionStandardAlgorithms.printBackward;
import static com.ntros.alg.recursion.RecursionStandardAlgorithms.printForward;
import static com.ntros.alg.recursion.RecursionStandardAlgorithms.reverse;
import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class RecursionStandardAlgorithmsTest {

  @Test
  public void arraySumTest() {
    assertEquals(15, arraySum(new int[]{1, 2, 3, 4, 5}, 0));
  }

  @Test
  public void arrayMaxTest() {
    assertEquals(5, arrayMax(new int[]{1, 2, 3, 4, 5}, 0));
  }

  @Test
  public void countOccurrencesTest() {
    assertEquals(3, count(new int[]{1, 9, 5, 9, 9, 1, 3}, 0, 9));
  }

  @Test
  public void printForwardAndBackwardTest() {
    int[] arr = new int[]{1, 3, 5};
    printForward(arr, 0);
    printBackward(arr, 0);
  }

  @Test
  public void factorialTest() {
    assertEquals(120, factorial(5));
  }

  @Test
  public void fibTest() {
    assertEquals(5, fib(5));
  }

  @Test
  public void powerTest() {
    assertEquals(9, power(3, 2));
  }

  @Test
  public void isPalindromeTest() {
    assertTrue(isPalindrome("abbba", 0, 4));
    assertFalse(isPalindrome("abbca", 0, 4));
  }

  @Test
  public void reverseTest() {
    assertEquals("rac", reverse("car"));
  }


}