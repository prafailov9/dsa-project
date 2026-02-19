package com.ntros.threads.queue;

import java.util.concurrent.locks.Lock;
import java.util.function.Supplier;

public class LockingUtils {


  public static <T> T runSafe(Supplier<T> supplier, Lock lock) {
    lock.lock();
    try {
      return supplier.get();
    } finally {
      lock.unlock();
    }
  }

  public static void runSafe(Runnable codeBlock, Lock lock) {
    lock.lock();
    try {
      codeBlock.run(); // Execute the passed lambda
    } finally {
      lock.unlock();
    }
  }

}
