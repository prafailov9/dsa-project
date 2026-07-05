package com.ntros.alg.stack;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class MonotonicIncreasingStackTest {

  private final Stack<Integer> monIntStack = new MonotonicIncreasingStack<>(Integer::compareTo);

  @Test
  public void addIncreasingItemsTest() {
    for (int i = 1; i <= 10; i++) {
      monIntStack.push(i);
    }
    assertEquals(10, monIntStack.size());
    assertEquals(10, monIntStack.top());
  }

  @Test
  public void addVariableItemsTest() {
    monIntStack.push(1);
    monIntStack.push(2);
    monIntStack.push(3);
    monIntStack.push(-2); // should remove all preceding
    monIntStack.push(1);

    assertEquals(2, monIntStack.size());
    assertEquals(1, monIntStack.top());


    monIntStack.push(-5);
    assertEquals(1, monIntStack.size());
    assertEquals(-5, monIntStack.top());
  }

}