package task1;

public class RaceCondition implements Runnable {

    private int n;

    @Override
    public void run() {
        n = n + 1;
    }

    public int getN() {
        return n;
    }
}
