package utils;

import javax.swing.*;
import java.awt.*;

public class ProgressBarUtil {

    private static int totalTests;
    private static int executedTests = 0;

    private static JFrame frame;
    private static JProgressBar progressBar;
    private static JLabel statusLabel;

    /**
     * Method Name: initUI
     * Author: Nikitta Kuriakose
     * Description: Initializes the Swing UI window with a progress bar and status label.
     * Return Type: void
     * Parameters:
     *   - String title: Title of the progress bar window
     */
    public static void initUI(String title) {
        SwingUtilities.invokeLater(() -> {
            frame = new JFrame(title);
            frame.setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
            frame.setSize(500, 120);
            frame.setLocationRelativeTo(null);

            JPanel panel = new JPanel(new BorderLayout(10, 10));
            panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

            progressBar = new JProgressBar(0, 100);
            progressBar.setStringPainted(true);

            statusLabel = new JLabel("Waiting to start...");
            statusLabel.setHorizontalAlignment(SwingConstants.CENTER);

            panel.add(progressBar, BorderLayout.CENTER);
            panel.add(statusLabel, BorderLayout.SOUTH);

            frame.setContentPane(panel);
            frame.setVisible(true);
        });
    }

    /**
     * Method Name: setTotalTests
     * Author: Nikitta Kuriakose
     * Description: Sets the total number of tests and resets the progress bar.
     * Return Type: void
     * Parameters:
     *   - int total: Total number of tests to execute
     */
    public static void setTotalTests(int total) {
        totalTests = Math.max(total, 1); // avoid divide-by-zero
        executedTests = 0;

        SwingUtilities.invokeLater(() -> {
            if (progressBar != null) {
                progressBar.setValue(0);
                progressBar.setString(String.format("0%% (0/%d)", totalTests));
            }
            if (statusLabel != null) {
                statusLabel.setText("Total Tests: " + totalTests);
            }
        });
    }

    /**
     * Method Name: updateProgress
     * Author: Nikitta Kuriakose
     * Description: Updates the progress bar and status label after each test execution.
     * Return Type: void
     * Parameters: None
     */
    public static synchronized void updateProgress() {
        executedTests = Math.min(executedTests + 1, totalTests);

        final int percent = (executedTests * 100) / totalTests;
        final String message = String.format("%d%% (%d/%d)", percent, executedTests, totalTests);

        SwingUtilities.invokeLater(() -> {
            if (progressBar != null) {
                progressBar.setValue(percent);
                progressBar.setString(message);
            }
            if (statusLabel != null) {
                if (executedTests >= totalTests) {
                    statusLabel.setText("Test Execution Completed");
                } else {
                    statusLabel.setText("Running tests...");
                }
            }
        });
    }

    /**
     * Method Name: close
     * Author: Nikitta Kuriakose
     * Description: Closes and disposes the progress bar window.
     * Return Type: void
     * Parameters: None
     */
    public static void close() {
        SwingUtilities.invokeLater(() -> {
            if (frame != null) {
                frame.dispose();
            }
        });
    }
}