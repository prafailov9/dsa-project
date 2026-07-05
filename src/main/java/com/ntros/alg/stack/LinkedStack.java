package com.ntros.alg.stack;

import java.util.concurrent.locks.ReentrantLock;

public class LinkedStack<E> extends AbstractStack<E> {

  private final ReentrantLock lock = new ReentrantLock();

  @Override
  public void push(E value) {
    lock.lock();
    try {
      var n = new Node<>(value);
      n.next = top;
      top = n;
      size++;
    } finally {
      lock.unlock();
    }
  }

  @Override
  public E pop() {
    lock.lock();
    try {
      if (top == null) {
        return null;
      }
      E e = top.value;
      top = top.next;
      size--;
      return e;
    } finally {
      lock.unlock();
    }
  }

  @Override
  public E top() {
    lock.lock();
    try {
      return top != null ? top.value : null;
    } finally {
      lock.unlock();
    }
  }

  @Override
  public int size() {
    lock.lock();
    try {
      return size;
    } finally {
      lock.unlock();
    }
  }

  @Override
  public boolean isEmpty() {
    lock.lock();
    try {
      return size == 0;
    } finally {
      lock.unlock();
    }
  }

}
