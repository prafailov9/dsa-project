package com.ntros.threads.queue;

import static com.ntros.threads.queue.LockingUtils.runSafe;

import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class BoundedBlockingQueue<E> implements Queue<E> {


  // use head as sentinel node, never holds items
  private final Node<E> head;
  private Node<E> tail;
  private final AtomicInteger size;
  private final int capacity;
  private final Lock putLock = new ReentrantLock();
  private final Lock takeLock = new ReentrantLock();
  private final Condition notFull;
  private final Condition notEmpty;

  public BoundedBlockingQueue(int capacity) {
    head = tail = new Node<>();
    this.capacity = capacity;
    size = new AtomicInteger(0);
    this.notEmpty = takeLock.newCondition();
    this.notFull = putLock.newCondition();
  }

  @Override
  public void put(E item) {
    // guard critical section with lock/unlock
    runSafe(() -> {
      while (size.get() == capacity) {
        await(notFull);
      }
      int sizeBeforePut = size.get();
      Node<E> node = new Node<>();
      node.item = item;
      // since isEmpty() reads size without locking head/tail 2 prods can race on first insert and corrupt state.
      // call copy of size
      tail.next = node;
      tail = node;
      size.incrementAndGet();
      if (sizeBeforePut == 0) {
        // signal consumers when size moves from 0 -> 1
        signalNotEmpty();
      }
    }, putLock);
  }


  @Override
  public E take() {
    return runSafe(() -> {
      while (isEmpty()) {
        await(notEmpty);
      }
      int sizeBeforeTake = size();
      Node<E> first = head.next;
      E item = first.item;
      head.next = first.next;
      if (tail == first) {
        tail = head;
      }
      size.decrementAndGet();
      if (capacity == sizeBeforeTake) {
        // signal prods when size moves from cap -> cap - 1
        signalNotFull();
      }
      return item;
    }, takeLock);

  }

  @Override
  public E peek() {
    return runSafe(() -> {
      Node<E> first = head.next;
      return first == null ? null : first.item;
    }, takeLock);

  }

  @Override
  public boolean isEmpty() {
    return size.get() == 0;
  }

  @Override
  public int size() {
    return size.get();
  }

  private void await(Condition cond) {
    try {
      cond.await();
    } catch (InterruptedException e) {
      Thread.currentThread().interrupt();
    }
  }

  private void signalNotEmpty() {
    takeLock.lock();
    notEmpty.signal();
    takeLock.unlock();
  }

  private void signalNotFull() {
    putLock.lock();
    notFull.signal();
    putLock.unlock();
  }

  private static final class Node<E> {

    E item;
    Node<E> next;

  }

}
