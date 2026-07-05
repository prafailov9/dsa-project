package com.ntros.alg.queue;


import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.locks.ReentrantLock;

public abstract class AbstractQueue<E> implements Queue<E> {

  protected Node<E> head;
  protected Node<E> tail;
  protected int size;

  protected final ReentrantLock lock = new ReentrantLock();

  @Override
  public void put(E item) throws InterruptedException {
    lock.lockInterruptibly();
    try {
      var n = new Node<>(item);
      if (isEmpty()) {
        head = tail = n;
      } else {
        head.next = n;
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
      tail = tail.next;
      if (tail == null) {
        head = null;
      }
      size--;
      return e;
    } finally {
      lock.unlock();
    }
  }

  @Override
  public E element() throws InterruptedException {
    return get(head);
  }

  @Override
  public E peek() throws InterruptedException {
    return get(tail);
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
  public List<E> toList() {
    lock.lock();
    try {
      Node<E> t = tail;
      List<E> l = new ArrayList<>();

      for (int i = 0; i < size; i++) {
        l.add(t.elem);
        t = t.next;
      }
      return l;
    } finally {
      lock.unlock();
    }
  }

  private E get(Node<E> node) throws InterruptedException {
    lock.lockInterruptibly();
    try {
      return node != null ? node.elem : null;
    } finally {
      lock.unlock();
    }
  }

  protected static final class Node<E> {

    E elem;
    Node<E> next;

    Node(E e) {
      elem = e;
    }

    @Override
    public boolean equals(Object o) {
      if (!(o instanceof Node<?> node)) {
        return false;
      }
      return Objects.equals(elem, node.elem) && Objects.equals(next, node.next);
    }

    @Override
    public int hashCode() {
      return Objects.hash(elem, next);
    }
  }

}
