package hw4;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public class Stepper {
    public enum Side {
        LEFT, RIGHT
    }

    private final List<Side> history = new CopyOnWriteArrayList<>();
    private boolean isLeftStepNext = true;

    public synchronized void leftStep() throws InterruptedException {
        while (!isLeftStepNext) {
            wait();
        }
        history.add(Side.LEFT);
        isLeftStepNext = false;
        notifyAll();
    }

    public synchronized void rightStep() throws InterruptedException {
        while (isLeftStepNext) {
            wait();
        }
        history.add(Side.RIGHT);
        isLeftStepNext = true;
        notifyAll();
    }

    public List<Side> getHistory() {
        return history;
    }
}