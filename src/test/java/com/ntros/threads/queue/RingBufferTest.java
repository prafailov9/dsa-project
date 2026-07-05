package com.ntros.threads.queue;

import static org.junit.jupiter.api.Assertions.*;

import com.ntros.alg.queue.AbstractBuffer;
import com.ntros.alg.queue.RingBuffer;
import java.util.List;
import org.junit.jupiter.api.Test;

class RingBufferTest {

  private static final int DEFAULT_CAPACITY = 5;

  private AbstractBuffer<Integer> buffer = new RingBuffer<>(DEFAULT_CAPACITY);

  @Test
  public void putItemsTest() throws InterruptedException {
    buffer.put(1);
    assertEquals(1, buffer.size());

    // reset
    buffer = new RingBuffer<>(DEFAULT_CAPACITY);
    int n = 5;
    putInRange(1, n);

    assertEquals(n, buffer.size());
    assertFalse(buffer.isEmpty());
  }

  @Test
  public void takeItemsTest() throws InterruptedException {
    int n = 5;
    putInRange(1, n);
    takeInRange(n);

    assertTrue(buffer.isEmpty());
    assertEquals(0, buffer.size());
  }

  @Test
  public void overwriteAtFullCapacityTest() throws InterruptedException {
    int n = DEFAULT_CAPACITY;
    putInRange(1, n);

    buffer.put(10);
    assertEquals(n, buffer.size());

    // reset
    buffer = new RingBuffer<>(DEFAULT_CAPACITY);
    putInRange(1, n);
    // overwrite all items
    putInRange(6, 10);
    assertEquals(n, buffer.size());
    assertEquals(List.of(6, 7, 8, 9, 10), buffer.toList());

    int c = 5;
    for (int i = 0; i < c; i++) {
      if (i != 0) {
        System.out.printf(",");
      }
      System.out.printf("%s", (i + 1) % c);
    }


  }

  private void putInRange(int origin, int bound) throws InterruptedException {
    for (int i = origin; i <= bound; i++) {
      buffer.put(i);
    }
  }

  private void takeInRange(int range) throws InterruptedException {
    for (int i = 1; i <= range; i++) {
      buffer.take();
    }
  }

  @Test
  public void isSortedTest() {
    // sorted in ASC
    assertTrue(isSorted(new int[]{1, 2, 3, 4, 5}));
    assertFalse(isSorted(new int[]{1, 2, 9, 4, 5}));
    assertTrue(isSorted(new int[]{}));

  }

  public boolean isSorted(int[] arr) {
    return isSorted(arr, 0);
  }

  private boolean isSorted(int[] arr, int i) {
    if (i >= arr.length - 1) {
      return true;
    }

    return arr[i] <= arr[i + 1] && isSorted(arr, i + 1);
  }

  @Test
  public void prodConsTest() {

  }


}