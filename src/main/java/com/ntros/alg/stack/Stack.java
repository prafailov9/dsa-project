package com.ntros.alg.stack;

public interface Stack<E> {

  void push(E value);

  E pop();

  E top();

  int size();

  boolean isEmpty();
}
