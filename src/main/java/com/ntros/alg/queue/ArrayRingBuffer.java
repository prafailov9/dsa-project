package com.ntros.alg.queue;

import java.util.List;
import java.util.concurrent.locks.ReentrantLock;

public class ArrayRingBuffer<E> extends AbstractBuffer<E> {

  private final Object[] elements;

  private int head;
  private int tail;

  private final ReentrantLock lock = new ReentrantLock();


  public ArrayRingBuffer(int capacity) {
    super(capacity);
    if (Integer.bitCount(capacity) != 1) {
      throw new IllegalArgumentException("Capacity must be power of 2");
    }
//    this.mask = capacity - 1;
    elements = new Object[capacity];
  }

  public void put(E item) throws InterruptedException {
    lock.lockInterruptibly();
    try {
      elements[head] = item;
      head = (head + 1) % capacity;

      if (size == capacity) {
        // overwrite → move tail forward
        tail = (tail + 1) % capacity;
      } else {
        size++;
      }
    } finally {
      lock.unlock();
    }
  }

  @Override
  public E take() throws InterruptedException {
    lock.lockInterruptibly();
    try {
      if (isEmpty()) {
        return null;
      }

      E e = (E) elements[tail];
      elements[tail] = null; // avoid mem leaks
      tail = moveIndex(tail);
      size--;
      return e;
    } finally {
      lock.unlock();
    }
  }

  @Override
  public E element() {
    lock.unlock();
    try {
      return (E) elements[head];
    } finally {
      lock.unlock();
    }
  }

  @Override
  public E peek() throws InterruptedException {
    lock.unlock();
    try {
      return (E) elements[tail];
    } finally {
      lock.unlock();
    }
  }

  @Override
  protected void onFull(E item) {
    // overwrite current tail and move indices forward
    elements[tail] = item;
    tail = (tail + 1) % capacity;
    head = (head + 1) % capacity;

  }

  /**
   * moves i forward one step (1 -> 2) until capacity is hit.
   * when i == capacity - 1 -> i % capacity = 0, wrapping around the buffer
   */
  private int moveIndex(int i) {
    return (i + 1) % capacity;
  }

  @Override
  public List<E> toList() {
    return List.of();
  }
}
