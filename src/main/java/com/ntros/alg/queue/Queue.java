package com.ntros.alg.queue;

public interface Queue<E> extends Collection<E> {

  void put(E item) throws InterruptedException;

  E take() throws InterruptedException;

  E element() throws InterruptedException;

  E peek() throws InterruptedException;

  boolean isEmpty();

  int size();

}
