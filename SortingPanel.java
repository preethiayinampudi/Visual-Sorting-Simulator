import javax.swing.*;
import java.awt.*;
import java.util.Arrays;

public class SortingPanel extends JPanel {
    private int[] array = new int[0];
    private int highlightedA = -1;
    private int highlightedB = -1;
    private int[] finalSortedIndices = null;

    public SortingPanel() {
        setBackground(Color.white);
    }

    public synchronized void setArray(int[] arr) {
        this.array = Arrays.copyOf(arr, arr.length);
        this.highlightedA = -1;
        this.highlightedB = -1;
        this.finalSortedIndices = null;
        repaint();
    }

    public synchronized int[] getArrayCopy() {
        return Arrays.copyOf(array, array.length);
    }

    public synchronized void swap(int i, int j) {
        int tmp = array[i];
        array[i] = array[j];
        array[j] = tmp;
        highlightedA = i;
        highlightedB = j;
        repaint();
    }

    public synchronized void highlight(int i, int j) {
        highlightedA = i;
        highlightedB = j;
        repaint();
    }

    public synchronized void markSortedIndices(int[] indices) {
        this.finalSortedIndices = Arrays.copyOf(indices, indices.length);
        repaint();
    }

    public synchronized void generateRandomArray(int size) {
        array = new int[size];
        for (int i = 0; i < size; i++) {
            array[i] = (int) (Math.random() * 400) + 10;
        }
        highlightedA = highlightedB = -1;
        finalSortedIndices = null;
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        int w = getWidth();
        int h = getHeight();
        int n = array.length;
        if (n == 0) {
            g.setColor(Color.DARK_GRAY);
            g.drawString("Array is empty. Click Randomize.", 20, 20);
            return;
        }
        int barWidth = Math.max(1, w / n);
        int max = 0;
        for (int v : array) if (v > max) max = v;
        for (int i = 0; i < n; i++) {
            int val = array[i];
            int barH = (int) ((double) val / max * (h - 30));
            int x = i * barWidth;
            int y = h - barH;
            if (i == highlightedA || i == highlightedB) {
                g.setColor(Color.RED);
            } else if (finalSortedIndices != null && contains(finalSortedIndices, i)) {
                g.setColor(new Color(34, 139, 34)); // green for sorted
            } else {
                g.setColor(new Color(70, 130, 180)); // steel blue
            }
            g.fillRect(x, y, barWidth - 2, barH);
            g.setColor(Color.BLACK);
            // Optionally draw small value if space permits
            if (barWidth > 18) {
                g.drawString(String.valueOf(val), x + 3, y + 12);
            }
        }
    }

    private boolean contains(int[] arr, int val) {
        if (arr == null) return false;
        for (int i : arr) if (i == val) return true;
        return false;
    }
}
