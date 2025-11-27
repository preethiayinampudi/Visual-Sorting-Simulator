import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import algorithms.*;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Sorting Visualizer - Java + Data Structures Lab");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setSize(1000, 700);
            frame.setLayout(new BorderLayout());

            SortingPanel sortingPanel = new SortingPanel();
            frame.add(sortingPanel, BorderLayout.CENTER);

            JPanel controls = new JPanel();
            controls.setLayout(new FlowLayout(FlowLayout.LEFT));

            String[] algorithms = {
                    "Bubble Sort",
                    "Selection Sort",
                    "Insertion Sort",
                    "Merge Sort",
                    "Quick Sort",
                    "Heap Sort"
            };
            JComboBox<String> algoCombo = new JComboBox<>(algorithms);
            controls.add(new JLabel("Algorithm:"));
            controls.add(algoCombo);

            JButton randomBtn = new JButton("Randomize");
            controls.add(randomBtn);

            JButton startBtn = new JButton("Start");
            JButton pauseBtn = new JButton("Pause");
            JButton stopBtn = new JButton("Stop");
            controls.add(startBtn);
            controls.add(pauseBtn);
            controls.add(stopBtn);

            JSlider sizeSlider = new JSlider(5, 200, 60);
            sizeSlider.setMajorTickSpacing(50);
            sizeSlider.setMinorTickSpacing(10);
            sizeSlider.setPaintTicks(true);
            sizeSlider.setPaintLabels(false);
            controls.add(new JLabel("Size:"));
            controls.add(sizeSlider);

            JSlider speedSlider = new JSlider(0, 200, 30); // delay in ms
            speedSlider.setMajorTickSpacing(50);
            speedSlider.setMinorTickSpacing(10);
            speedSlider.setPaintTicks(true);
            controls.add(new JLabel("Delay(ms):"));
            controls.add(speedSlider);

            frame.add(controls, BorderLayout.NORTH);

            JPanel bottom = new JPanel(new FlowLayout(FlowLayout.LEFT));
            JLabel status = new JLabel("Ready");
            bottom.add(status);
            frame.add(bottom, BorderLayout.SOUTH);

            AlgorithmController controller = new AlgorithmController(sortingPanel, status);

            // Actions
            randomBtn.addActionListener(e -> {
                controller.stop();
                sortingPanel.generateRandomArray(sizeSlider.getValue());
            });

            sizeSlider.addChangeListener(e -> {
                controller.stop();
                sortingPanel.generateRandomArray(sizeSlider.getValue());
            });

            startBtn.addActionListener(e -> {
                controller.setDelay(speedSlider.getValue());
                String sel = (String) algoCombo.getSelectedItem();
                switch (sel) {
                    case "Bubble Sort":
                        controller.start(new BubbleSort(sortingPanel));
                        break;
                    case "Selection Sort":
                        controller.start(new SelectionSort(sortingPanel));
                        break;
                    case "Insertion Sort":
                        controller.start(new InsertionSort(sortingPanel));
                        break;
                    case "Merge Sort":
                        controller.start(new MergeSort(sortingPanel));
                        break;
                    case "Quick Sort":
                        controller.start(new QuickSort(sortingPanel));
                        break;
                    case "Heap Sort":
                        controller.start(new HeapSort(sortingPanel));
                        break;
                    default:
                        JOptionPane.showMessageDialog(frame, "Algorithm not implemented");
                }
            });

            pauseBtn.addActionListener(e -> controller.togglePause());

            stopBtn.addActionListener(e -> controller.stop());

            // Initial array
            sortingPanel.generateRandomArray(sizeSlider.getValue());

            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        });
    }
}
