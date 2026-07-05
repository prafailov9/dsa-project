package com.ntros.threads;

/**
 * A fairness-enforced monitor that eliminates contention by allowing only one active thread.
 */
public class FairOrderMutex {

  // all resources should have global order

  // counters
  private final int threads;
  private final int cycles;
  // order check
  private int ticket = 0;

  private final Object lock = new Object();
  private boolean running = true;

  FairOrderMutex(int threads, int cycles) {
    this.threads = threads <= 1 ? 2 : threads;
    this.cycles = cycles <= 0 ? 1 : cycles;
  }

  public void enter(int id) throws InterruptedException {
    int cycle = 0;
    synchronized (lock) {
      while (running) {
        while (id != ticket) {
          try {
            lock.wait();
          } catch (InterruptedException e) {
            throw new RuntimeException(e);
          }
        }
        String name = Thread.currentThread().getName();
        System.out.printf("%s running...\n", name);
        Thread.sleep(100);
        System.out.printf("%s done.\n", name);
        ticket++;
        cycle++;
        if (ticket == threads) {
          ticket = 0;
        }
        if (cycle == cycles) {
          running = false;
        }
        lock.notifyAll();
      }
    }
  }

  public static void main(String[] args) {
    int n = 5;
    int cycleCount = 10;
    FairOrderMutex fom = new FairOrderMutex(n, cycleCount);

    Thread[] threads = new Thread[n];

    for (int i = 0; i < threads.length; i++) {
      int id = i;
      threads[i] = new Thread(() -> {
        try {
          fom.enter(id);
        } catch (InterruptedException e) {
          throw new RuntimeException(e);
        }
      }, "t" + (id + 1));
      threads[i].start();
    }

    try {
      for (Thread t : threads) {
        t.join();
      }
    } catch (InterruptedException ex) {
      throw new RuntimeException();
    }

  }

}
