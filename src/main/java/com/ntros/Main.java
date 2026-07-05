package com.ntros;

import java.util.concurrent.atomic.AtomicInteger;

public class Main {

  AtomicInteger x = new AtomicInteger();

  // MT
  public static void main(String[] args) throws InterruptedException {
    Main m = new Main();
    int n = 10;
    Thread t1 = new Thread(() -> m.increment(n), "t1-worker");
    Thread t2 = new Thread(() -> m.increment(n), "t2-worker");

    t1.start();
    t2.start();

    t1.join();
    t2.join();
    System.out.printf("Main thread received: %s\n", m.x);
  }

  void increment(int times) {
    String name = Thread.currentThread().getName();
    for (int i = 1; i <= times; i++) {
      try {
        Thread.sleep(300);
      } catch (InterruptedException e) {
        throw new RuntimeException(e);
      }

      int before = x.getAndIncrement();
      System.out.printf("%s increments %s = %s\n", name, before, before + 1);
    }
  }
}
