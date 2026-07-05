package com.ntros.alg.stack;

public abstract class AbstractStack<E> implements Stack<E> {

  protected Node<E> top;
  protected int size;

  protected static final class Node<E> {

    protected E value;
    protected Node<E> next;

    protected Node(E e) {
      value = e;
    }

  }
}
