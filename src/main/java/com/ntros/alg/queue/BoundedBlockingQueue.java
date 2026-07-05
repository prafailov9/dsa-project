package com.ntros.alg.queue;

import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;

public class BoundedBlockingQueue<E> implements Queue<E> {

  private static final class Node<E> {

    E item;
    Node<E> next;

    Node(E item) {
      this.item = item;
    }
  }

  // sentinel head
  private final Node<E> head;
  private Node<E> tail;

  private final int capacity;
  private final AtomicInteger size = new AtomicInteger(0);

  private final ReentrantLock putLock = new ReentrantLock();
  private final ReentrantLock takeLock = new ReentrantLock();

  private final Condition notFull;
  private final Condition notEmpty;

  public BoundedBlockingQueue(int capacity) {
    if (capacity <= 0) {
      throw new IllegalArgumentException();
    }
    this.capacity = capacity;

    head = tail = new Node<>(null);

    notFull = putLock.newCondition();
    notEmpty = takeLock.newCondition();
  }

  @Override
  public void put(E item) throws InterruptedException {
    if (item == null) {
      throw new NullPointerException();
    }
    int prevSize;
    putLock.lockInterruptibly();
    try {
      // while producer at capacity, wait
      while (size.get() == capacity) {
        notFull.await();
      }

      Node<E> node = new Node<>(item);
      tail.next = node;
      tail = node;

      prevSize = size.getAndIncrement();
    } finally {
      putLock.unlock();
    }
    // if the queue size transitions from 0 to 1, awake any sleeping consumers
    if (prevSize == 0) {
      signalNotEmpty();
    }
  }

  @Override
  public E take() throws InterruptedException {
    E item;
    Node<E> first;
    int prevSize;

    takeLock.lockInterruptibly();
    try {
      while (size.get() == 0) {
        notEmpty.await();
      }
      first = head.next;
      item = first.item;
      head.next = first.next;
      prevSize = size.getAndDecrement();
    } finally {
      takeLock.unlock();
    }

    /// edge cases logic:

    // 1. if the queue is empty after this take() call (queue.size transitioned from 1 to 0)
    // Recheck tail == first under putLock to avoid corrupting tail
    // if a producer appended a new node between lock releases.
    if (prevSize == 1) {
      putLock.lock();
      try {
        if (tail == first) {
          tail = head;
        }
      } finally {
        putLock.unlock();
      }
    }

    // 2.  if queue size transitioned from max capacity to max - 1, awake any sleeping producers
    if (prevSize == capacity) {
      signalNotFull();
    }

    return item;
  }

  @Override
  public E element() {
    takeLock.lock();
    try {
      Node<E> first = head.next;
      return first == null ? null : first.item;
    } finally {
      takeLock.unlock();
    }
  }


  @Override
  public E peek() {
    takeLock.lock();
    try {
      Node<E> last = tail.next;
      return last == null ? null : last.item;
    } finally {
      takeLock.unlock();
    }
  }


  @Override
  public boolean isEmpty() {
    return size.get() == 0;
  }

  @Override
  public int size() {
    return size.get();
  }


  @Override
  public List<E> toList() {
    return List.of();
  }

  // awake consumers
  private void signalNotEmpty() {
    takeLock.lock();
    try {
      notEmpty.signal();
    } finally {
      takeLock.unlock();
    }
  }

  // awake producers
  private void signalNotFull() {
    putLock.lock();
    try {
      notFull.signal();
    } finally {
      putLock.unlock();
    }
  }
}
