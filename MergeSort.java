package algorithms;

import java.util.Arrays;

public class MergeSort implements RunnableAlgorithm {
    private AlgorithmContext ctx;
    private int delay;
    private int[] aux;

    @Override
    public void setContext(AlgorithmContext ctx, int defaultDelay) {
        this.ctx = ctx;
        this.delay = defaultDelay;
    }

    @Override
    public void run(int[] arr) throws InterruptedException {
        aux = new int[arr.length];
        mergesort(arr, 0, arr.length - 1);
        ctx.finished();
    }

    private void mergesort(int[] arr, int l, int r) throws InterruptedException {
        if (l >= r) return;
        int m = (l + r) / 2;
        mergesort(arr, l, m);
        mergesort(arr, m + 1, r);
        merge(arr, l, m, r);
    }

    private void merge(int[] arr, int l, int m, int r) throws InterruptedException {
        int i = l, j = m + 1, k = l;
        int[] base = ctx.getArray();
        for (int idx = l; idx <= r; idx++) aux[idx] = base[idx];
        while (i <= m && j <= r) {
            ctx.compare(i, j);
            if (aux[i] <= aux[j]) {
                // place aux[i] at position k
                setAt(k, aux[i]);
                i++;
            } else {
                setAt(k, aux[j]);
                j++;
            }
            k++;
        }
        while (i <= m) {
            setAt(k++, aux[i++]);
        }
        while (j <= r) {
            setAt(k++, aux[j++]);
        }
    }

    // helper to set value at position idx by performing a visual overwrite (swap-ish)
    private void setAt(int idx, int value) throws InterruptedException {
        int[] current = ctx.getArray();
        // find current position of 'value' in visible array segment [idx..end] if possible, else overwrite:
        // Simpler approach: overwrite by setting array values directly through context.setArray
        int[] copy = current.clone();
        copy[idx] = value;
        ctx.setArray(copy);
        Thread.sleep(delay);
        if (Thread.currentThread().isInterrupted()) throw new InterruptedException();
    }

    @Override
    public String getName() {
        return "Merge Sort";
    }
}
