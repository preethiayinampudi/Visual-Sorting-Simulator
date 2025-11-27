package algorithms;

public class QuickSort implements RunnableAlgorithm {
    private AlgorithmContext ctx;
    private int delay;

    @Override
    public void setContext(AlgorithmContext ctx, int defaultDelay) {
        this.ctx = ctx;
        this.delay = defaultDelay;
    }

    @Override
    public void run(int[] arr) throws InterruptedException {
        quicksort(0, arr.length - 1);
        ctx.finished();
    }

    private void quicksort(int low, int high) throws InterruptedException {
        if (low < high) {
            int p = partition(low, high);
            quicksort(low, p - 1);
            quicksort(p + 1, high);
        }
    }

    private int partition(int low, int high) throws InterruptedException {
        int[] a = ctx.getArray();
        int pivot = a[high];
        int i = low - 1;
        for (int j = low; j < high; j++) {
            ctx.compare(j, high); // compare with pivot
            if (ctx.getArray()[j] <= pivot) {
                i++;
                ctx.swap(i, j);
            }
        }
        ctx.swap(i + 1, high);
        return i + 1;
    }

    @Override
    public String getName() {
        return "Quick Sort";
    }
}
