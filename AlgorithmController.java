import javax.swing.*;
import java.util.Arrays;

public class AlgorithmController {
    private SortingPanel panel;
    private Thread worker;
    private volatile boolean paused = false;
    private volatile boolean stopped = true;
    private JLabel statusLabel;
    private int delay = 30; // ms

    public AlgorithmController(SortingPanel panel, JLabel statusLabel) {
        this.panel = panel;
        this.statusLabel = statusLabel;
    }

    public void setDelay(int ms) {
        this.delay = Math.max(0, ms);
    }

    public void start(RunnableAlgorithm algorithm) {
        stop(); // ensure previous stopped
        stopped = false;
        paused = false;
        int[] arr = panel.getArrayCopy();

        worker = new Thread(() -> {
            SwingUtilities.invokeLater(() -> statusLabel.setText("Running: " + algorithm.getName()));
            try {
                algorithm.setContext(new AlgorithmContext() {
                    @Override
                    public void swap(int i, int j) {
                        panel.swap(i, j);
                        sleepDelay();
                        waitWhilePaused();
                    }

                    @Override
                    public void compare(int i, int j) {
                        panel.highlight(i, j);
                        sleepDelay();
                        waitWhilePaused();
                    }

                    @Override
                    public void setArray(int[] newArr) {
                        panel.setArray(newArr);
                    }

                    @Override
                    public int[] getArray() {
                        return panel.getArrayCopy();
                    }

                    @Override
                    public void finished() {
                        // mark all indices as sorted
                        int[] idx = new int[panel.getArrayCopy().length];
                        for (int i = 0; i < idx.length; i++) idx[i] = i;
                        panel.markSortedIndices(idx);
                    }
                }, delay);
                algorithm.run(arr);
                SwingUtilities.invokeLater(() -> statusLabel.setText("Completed: " + algorithm.getName()));
            } catch (InterruptedException ie) {
                SwingUtilities.invokeLater(() -> statusLabel.setText("Stopped"));
            } catch (Exception ex) {
                SwingUtilities.invokeLater(() -> statusLabel.setText("Error: " + ex.getMessage()));
                ex.printStackTrace();
            } finally {
                stopped = true;
            }
        });
        worker.start();
    }

    public void togglePause() {
        if (stopped) return;
        paused = !paused;
        statusLabel.setText(paused ? "Paused" : "Running");
    }

    public void stop() {
        paused = false;
        if (worker != null && worker.isAlive()) {
            worker.interrupt();
            try {
                worker.join(50);
            } catch (InterruptedException e) {
                // ignore
            }
        }
        stopped = true;
        SwingUtilities.invokeLater(() -> statusLabel.setText("Stopped"));
    }

    private void sleepDelay() {
        try {
            Thread.sleep(Math.max(0, delay));
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    private void waitWhilePaused() throws InterruptedException {
        while (paused) {
            if (Thread.currentThread().isInterrupted()) throw new InterruptedException();
            Thread.sleep(50);
        }
    }
}
