package task1;

import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;

public class RaceConditionFix implements Runnable {

    private int n;

    ReentrantLock lock = new ReentrantLock();

    @Override
    public void run() {
        lock.lock();
        try {
            n = n + 1;
        }finally {
            lock.unlock();
        }
    }

    public int getN() {
        return n;
    }
}
