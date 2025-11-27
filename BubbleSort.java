package algorithms;

import java.util.Arrays;

public class BubbleSort implements RunnableAlgorithm {
    private AlgorithmContext ctx;
    private int delay;

    @Override
    public void setContext(AlgorithmContext ctx, int defaultDelay) {
        this.ctx = ctx;
        this.delay = defaultDelay;
    }

    @Override
    public void run(int[] arr) throws InterruptedException {
        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - 1 - i; j++) {
                ctx.compare(j, j + 1);
                if (ctx.getArray()[j] > ctx.getArray()[j + 1]) {
                    ctx.swap(j, j + 1);
                }
            }
        }
        ctx.finished();
    }

    @Override
    public String getName() {
        return "Bubble Sort";
    }
}
