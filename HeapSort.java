package algorithms;

public class HeapSort implements RunnableAlgorithm {
    private AlgorithmContext ctx;
    private int n;

    @Override
    public void setContext(AlgorithmContext ctx, int defaultDelay) {
        this.ctx = ctx;
    }

    @Override
    public void run(int[] arr) throws InterruptedException {
        n = arr.length;
        // Build heap (rearrange array)
        for (int i = n / 2 - 1; i >= 0; i--) heapify(n, i);
        // One by one extract an element from heap
        for (int i = n - 1; i > 0; i--) {
            ctx.swap(0, i);
            heapify(i, 0);
        }
        ctx.finished();
    }

    private void heapify(int heapSize, int root) throws InterruptedException {
        int largest = root;
        int l = 2 * root + 1;
        int r = 2 * root + 2;

        if (l < heapSize) {
            ctx.compare(l, largest);
            if (ctx.getArray()[l] > ctx.getArray()[largest]) largest = l;
        }
        if (r < heapSize) {
            ctx.compare(r, largest);
            if (ctx.getArray()[r] > ctx.getArray()[largest]) largest = r;
        }
        if (largest != root) {
            ctx.swap(root, largest);
            heapify(heapSize, largest);
        }
    }

    @Override
    public String getName() {
        return "Heap Sort";
    }
}
