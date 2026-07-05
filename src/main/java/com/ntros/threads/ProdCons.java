package com.ntros.threads;

import java.util.ArrayList;
import java.util.List;

public class ProdCons {

  private static final int DEFAULT_CAPACITY = 1;
  private static final int DEFAULT_TOTAL_CYCLES = 1;


  private final List<Integer> queue = new ArrayList<>();
  private final int capacity;
  private final Object lock = new Object();
  private boolean running = true;
  private final int totalCycles;

  ProdCons(int capacity, int totalCycles) {
    this.capacity = capacity <= 0 ? DEFAULT_CAPACITY : capacity;
    this.totalCycles = totalCycles <= 0 ? DEFAULT_TOTAL_CYCLES : totalCycles;
  }

  private void produce() {
    int i = 1;
    int currentCycle = 0;
    synchronized (lock) {
      while (running) {
        while (queue.size() == capacity) {
          try {
            lock.wait();
          } catch (InterruptedException e) {
            throw new RuntimeException(e);
          }
        }

        queue.add(i);
        System.out.printf("[producer]: added %s. Queue size: %s\n", i, queue.size());
        i++;
        currentCycle++;
        if (currentCycle == totalCycles) {
          running = false;
        }
        lock.notifyAll();
      }
    }

  }

  private void consume() {
    synchronized (lock) {
      while (running || !queue.isEmpty()) {

        while (queue.isEmpty()) {
          try {
            lock.wait();
          } catch (InterruptedException e) {
            throw new RuntimeException(e);
          }
        }

        int i = queue.removeFirst();
        System.out.printf("[consumer]: took %s. Queue size: %s\n", i, queue.size());
        lock.notifyAll();
      }
    }
  }

  public static void main(String[] args) {
    ProdCons prodCons = new ProdCons(5, 100_00);

    Thread p = new Thread(prodCons::produce, "producer");
    Thread c = new Thread(prodCons::consume, "consumer");

    p.start();
    c.start();

    try {
      p.join();
      c.join();
    } catch (InterruptedException e) {
      throw new RuntimeException(e);
    }
  }

}
