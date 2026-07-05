package com.ntros.alg.queue;

import java.util.ArrayList;
import java.util.List;

public class RingBuffer<E> extends AbstractBuffer<E> {

  public RingBuffer(int capacity) {
    super(capacity);
  }

  @Override
  public void put(E item) throws InterruptedException {
    lock.lockInterruptibly();
    try {
      if (size == capacity) {
        onFull(item);
        return;
      }
      var n = new Node<>(item);
      if (isEmpty()) {
        head = tail = n;
        // attach head node to point at the tail
        head.next = tail;
      } else {
        // attach new node to point to tail
        n.next = tail;
        // attach head node to the new node
        head.next = n;
        // move head pointer to new node
        head = n;
      }
      size++;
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
      E e = tail.elem;
      // move tail pointer forward, marks current tail node for removal
      tail = tail.next;
      // attach head node to new tail
      head.next = tail;
      size--;
      if (isEmpty()) {
        tail = head = null;
      }
      return e;
    } finally {
      lock.unlock();
    }
  }

  @Override
  protected void onFull(E item) {
    // overwrite data in tail node
    tail.elem = item;
    // move tail pointer forward
    tail = tail.next;
    // move head pointer forward
    head = head.next;
  }
}
