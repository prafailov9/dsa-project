package com.ntros.alg.stack;

import java.util.Comparator;
import java.util.Objects;

public class MonotonicIncreasingStack<E> extends AbstractStack<E> {

  private final Comparator<? super E> comparator;

  public MonotonicIncreasingStack(Comparator<? super E> comparator) {
    this.comparator = Objects.requireNonNull(comparator);
  }

  @Override
  public void push(E value) {
    // strictly increasing order, no duplicates
    while (!isEmpty() && comparator.compare(top(), value) >= 0) {
      pop();
    }
    attachNode(new Node<>(value));
  }

  @Override
  public E pop() {
    if (isEmpty()) {
      return null;
    }
    E v = top.value;
    top = top.next;
    size--;
    return v;
  }

  @Override
  public E top() {
    return isEmpty() ? null : top.value;
  }

  @Override
  public int size() {
    return size;
  }

  @Override
  public boolean isEmpty() {
    return size == 0;
  }

  private void attachNode(Node<E> n) {
    n.next = top;
    top = n;
    size++;
  }

}
