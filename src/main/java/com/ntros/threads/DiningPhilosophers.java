package com.ntros.threads;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.function.IntConsumer;

public class DiningPhilosophers {

  // thread count
  private final int philosophers;
  private final int totalCycles;
  private final Fork[] forks;
  private final Object entryLock = new Object();

  // ticket: next number to hand out (incremented when a thread finishes thinking)
  // turn:   next number to eat     (incremented after eating completes)
  // together they implement a FIFO bakery-style queue for serializedEnter
  private int ticket = 0;
  private int turn = 0;

  // tracks which forks are not currently held by an eating thread — used by boundedEnter
  private final Set<Integer> freeForks;

  // FIFO queue of thread IDs waiting to eat — position determines priority in boundedEnter
  private final List<Integer> waiting;


  DiningPhilosophers(int philosophers, int totalCycles) {
    this.philosophers = philosophers;
    this.totalCycles = totalCycles;

    this.forks = new Fork[philosophers];
    this.freeForks = new HashSet<>();
    this.waiting = new ArrayList<>();
    for (int i = 0; i < forks.length; i++) {
      forks[i] = new Fork(i);
      freeForks.add(forks[i].index);
    }
  }

  /**
   * Deadlock-free via resource hierarchy: always acquire the lower-numbered fork first.
   * This imposes a global lock ordering, breaking the circular-wait condition that causes deadlock.
   * No fairness guarantee — a thread can starve if neighbors keep acquiring forks.
   * <p>
   * Real-world analogy: lock ordering in OS kernels and database engines (e.g. PostgreSQL).
   */
  void enterWithOrdering(int id) {
    String name = Thread.currentThread().getName();
    for (int i = 0; i < totalCycles; i++) {
      think(300, name);
      // always acquire min before max — same global order for all threads prevents circular wait
      synchronized (getMin(id)) {
        synchronized (getMax(id)) {
          System.out.printf("%s eating...\n", name);
          System.out.printf("%s done.\n", name);
        }
      }
    }
  }

  /**
   * Fairness via FIFO ticket queue — similar to ReentrantLock(true) fair mode and Semaphore(n,
   * true).
   * Each thread takes a ticket number after thinking. Only the thread whose ticket
   * matches the current turn may eat. No fork-level locking needed — entryLock serializes
   * everything.
   * <p>
   * Tradeoff: zero concurrency. Only one thread eats at a time regardless of fork
   * availability.
   * <p>
   * id is unused — ordering is determined by ticket arrival, not thread identity.
   */
  void serializedEnter(int id) {
    String name = Thread.currentThread().getName();
    for (int i = 0; i < totalCycles; i++) {
      think(500, name);
      synchronized (entryLock) {
        // claim a position in the queue after thinking
        int currentTicket = ticket++;
        // wait until it's our turn — guards against spurious wakeups
        while (currentTicket != turn) {
          try {
            entryLock.wait();
          } catch (InterruptedException e) {
            throw new RuntimeException(e);
          }
        }
        System.out.printf("%s eating...\n", name);
        System.out.printf("%s done.\n", name);
        // release turn and wake all waiters so the next ticket holder can proceed
        turn++;
        entryLock.notifyAll();
      }
    }
  }

  /**
   * FIFO waiter queue with concurrent eating — similar to connection pool managers (e.g. HikariCP).
   * threads queue up after thinking. A thread may eat only if:
   * 1. both their forks are free, AND
   * 2. no thread ahead of them in the queue needs either of those forks.
   * <p>
   * This preserves FIFO fairness while allowing non-conflicting threads to eat concurrently.
   * Eating happens outside entryLock so other threads can be unblocked while eating proceeds.
   */
  void enterBoundedWaiting(int id) {
    String name = Thread.currentThread().getName();
    for (int i = 0; i < totalCycles; i++) {
      think(500, name);
      Fork min = getMin(id);
      Fork max = getMax(id);
      synchronized (entryLock) {
        // join the queue — position here determines priority
        waiting.add(id);
        boolean blocked = isBlocked(id, min, max);
        while (blocked) {
          try {
            entryLock.wait();
          } catch (InterruptedException e) {
            throw new RuntimeException(e);
          }
          // recheck on every wakeup — condition may have changed or wakeup may be spurious
          blocked = isBlocked(id, min, max);
        }
        // mark forks as taken before releasing entryLock so no other thread can claim them
        freeForks.remove(min.index);
        freeForks.remove(max.index);
      }

      // eat outside entryLock — allows non-conflicting threads to proceed concurrently
      System.out.printf("%s eating...\n", name);
      System.out.printf("%s done.\n", name);

      synchronized (entryLock) {
        // leave the queue and return forks before notifying, so isBlocked sees consistent state
        waiting.remove(Integer.valueOf(id));
        freeForks.add(min.index);
        freeForks.add(max.index);
        entryLock.notifyAll();
      }
    }
  }

  /**
   * A thread is blocked if:
   * - either fork is not free (held by an eating thread), OR
   * - a thread ahead in the waiting queue needs at least one of the same forks.
   * <p>
   * Only threads strictly ahead in the queue can block — those behind never do.
   * This enforces FIFO priority without fully serializing execution.
   */
  private boolean isBlocked(int id, Fork min, Fork max) {
    // check fork availability first — no point checking queue if forks are held
    if (!freeForks.contains(min.index) || !freeForks.contains(max.index)) {
      return true;
    }
    for (Integer ahead : waiting) {
      if (ahead == id) {
        // reached current id position — no conflicting thread found ahead
        return false;
      }
      Fork aheadMin = getMin(ahead);
      Fork aheadMax = getMax(ahead);
      // conflict: at least one fork is shared with a thread ahead of current id
      if (min.index == aheadMin.index || min.index == aheadMax.index || max.index == aheadMin.index
          || max.index == aheadMax.index) {
        return true;
      }
    }
    // fallback: id not found in waiting list — should not happen under normal operation
    return false;
  }

  private void think(int ms, String name) {
    try {
      System.out.printf("%s thinking...\n", name);
      Thread.sleep(ms);
    } catch (InterruptedException e) {
      throw new RuntimeException(e);
    }
  }

  /**
   * Fork assignment per thread (5 threads example):
   * p0 -> forks 0 and 1,  min=0, max=1
   * p1 -> forks 1 and 2,  min=1, max=2
   * p2 -> forks 2 and 3,  min=2, max=3
   * p3 -> forks 3 and 4,  min=3, max=4
   * p4 -> forks 4 and 0,  min=0, max=4  <-- wraps around
   * <p>
   * Always acquiring min before max gives a global lock order, preventing circular wait.
   */
  private Fork getMin(int id) {
    int x = (id + 1) % philosophers;
    return forks[id].index > forks[x].index ? forks[x] : forks[id];
  }

  private Fork getMax(int id) {
    int x = (id + 1) % philosophers;
    return forks[id].index > forks[x].index ? forks[id] : forks[x];
  }

  public static void main(String[] args) {
    int n = 5;
    DiningPhilosophers dp = new DiningPhilosophers(n, 10);
    runDP(dp::enterWithOrdering, n);
    runDP(dp::serializedEnter, n);
    runDP(dp::enterBoundedWaiting, n);
  }

  private static void runDP(IntConsumer strategy, int n) {
    Thread[] threads = new Thread[n];
    for (int i = 0; i < n; i++) {
      int id = i;
      threads[i] = new Thread(() -> strategy.accept(id), "p" + id);
    }
    for (Thread t : threads) {
      t.start();
    }
    for (Thread t : threads) {
      try {
        t.join();
      } catch (InterruptedException e) {
        Thread.currentThread().interrupt();
        throw new RuntimeException(e);
      }
    }
  }

  private record Fork(int index) {

  }
}