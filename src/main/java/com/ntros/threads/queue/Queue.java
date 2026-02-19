package com.ntros.threads.queue;

public interface Queue<E> {

  void put(E item);

  E take();

  E peek();

  boolean isEmpty();

  int size();

}
