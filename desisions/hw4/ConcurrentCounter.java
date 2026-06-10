package hw4;

import java.util.concurrent.atomic.AtomicLong;


class TicketLock {
    private final AtomicLong nextTicket = new AtomicLong(0);
    private volatile long nowServing = 0;

    public void lock() {
        long myTicket = nextTicket.getAndIncrement();
        
        while (myTicket != nowServing) {
            Thread.yield(); 
        }
    }

    public void unlock() {
        nowServing++;
    }
}

class ConcurrentCounter {
    private long value = 0;
    private final TicketLock lock = new TicketLock();

    void increment() {
        lock.lock();
        try {
            value++;
        } finally {
            lock.unlock();
        }
    }
    long getValue() {
        lock.lock();
        try {
            return value;
        } finally {
            lock.unlock();
        }
    }
}