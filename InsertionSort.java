package algorithms;

public class InsertionSort implements RunnableAlgorithm {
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
        for (int i = 1; i < n; ++i) {
            int key = ctx.getArray()[i];
            int j = i - 1;
            while (j >= 0 && ctx.getArray()[j] > key) {
                ctx.compare(j, j + 1);
                // move element one step right: perform swaps to show animation
                ctx.swap(j + 1, j);
                j = j - 1;
            }
        }
        ctx.finished();
    }

    @Override
    public String getName() {
        return "Insertion Sort";
    }
}
