package com.ntros.alg.queue;

import java.util.List;

public abstract class AbstractBuffer<E> extends AbstractQueue<E> {

  protected final int capacity;

  protected AbstractBuffer(int capacity) {
    if (capacity <= 0) {
      throw new IllegalArgumentException("Capacity must be > 0");
    }
    this.capacity = capacity;

  }


  @Override
  public E element() {
    return null;
  }

  protected abstract void onFull(E item);

}
