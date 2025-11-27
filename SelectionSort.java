package algorithms;

public class SelectionSort implements RunnableAlgorithm {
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
        for (int i = 0; i < n; i++) {
            int minIdx = i;
            for (int j = i + 1; j < n; j++) {
                ctx.compare(minIdx, j);
                if (ctx.getArray()[j] < ctx.getArray()[minIdx]) {
                    minIdx = j;
                }
            }
            if (minIdx != i) ctx.swap(i, minIdx);
        }
        ctx.finished();
    }

    @Override
    public String getName() {
        return "Selection Sort";
    }
}
