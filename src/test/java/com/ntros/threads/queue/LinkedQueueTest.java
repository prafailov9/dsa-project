package com.ntros.threads.queue;

import static org.junit.jupiter.api.Assertions.*;

import com.ntros.alg.queue.LinkedQueue;
import com.ntros.alg.queue.Queue;
import org.junit.jupiter.api.Test;

class LinkedQueueTest {

  private Queue<Integer> queue = new LinkedQueue<>();

  @Test
  public void putItemsTest() throws InterruptedException {
    queue.put(1);
    assertEquals(1, queue.size());

    // reset
    queue = new LinkedQueue<>();
    int n = 5;
    putInRange(n);

    assertEquals(n, queue.size());

  }

  @Test
  public void takeItemsTest() throws InterruptedException {
    int expected = 1;
    queue.put(expected);
    int actual = queue.take();

    assertEquals(expected, actual);

    //reset
    queue = new LinkedQueue<>();

    int n = 5;
    putInRange(n);
    takeInRange(n);

    assertTrue(queue.isEmpty());
    assertEquals(0, queue.size());
  }

  private void putInRange(int range) throws InterruptedException {
    for (int i = 1; i <= range; i++) {
      queue.put(i);
    }
  }

  private void takeInRange(int range) throws InterruptedException {
    for (int i = 1; i <= range; i++) {
      queue.take();
    }
  }

}