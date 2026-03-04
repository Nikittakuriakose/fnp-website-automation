package utils;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import java.io.FileWriter;
import java.io.IOException;
import java.io.File;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Class Name: ResultCollectorListener
 * Author: Nikitta Kuriakose
 * Description: Listener class that collects test results and stores them in a CSV file.
 */
public class ResultCollectorListener implements ITestListener {

    private static final String HISTORY_PATH =
            System.getProperty("user.dir") + "/reports/history.csv";

    private String currentRunId;

    /**
     * Method Name: onStart
     * Author: Nikitta Kuriakose
     * Description: Initializes the run ID and ensures the reports directory and history file exist.
     * Return Type: void
     */
    @Override
    public void onStart(ITestContext context) {
        currentRunId = DateTimeFormatter.ofPattern("yyyyMMddHHmmss")
                .format(LocalDateTime.now());
        System.out.println("[ResultCollector] RunId: " + currentRunId);

        File dir = new File(System.getProperty("user.dir") + "/reports");
        if (!dir.exists()) dir.mkdirs();

        File f = new File(HISTORY_PATH);
        if (!f.exists()) {
            try (FileWriter w = new FileWriter(f, true)) {
                w.write("runId,testName,className,status,durationMs,exception,datetime\n");
            } catch (IOException e) {
                System.err.println("[ResultCollector] Failed to init history file: " + e.getMessage());
            }
        }
    }

    /**
     * Method Name: onTestSuccess
     * Author: Nikitta Kuriakose
     * Description: Records the result of a successful test execution.
     * Return Type: void
     */
    @Override
    public void onTestSuccess(ITestResult result) {
        record(result, "PASS");
    }

    /**
     * Method Name: onTestFailure
     * Author: Nikitta Kuriakose
     * Description: Records the result of a failed test execution.
     * Return Type: void
     */
    @Override
    public void onTestFailure(ITestResult result) {
        record(result, "FAIL");
    }

    /**
     * Method Name: onTestSkipped
     * Author: Nikitta Kuriakose
     * Description: Records the result of a skipped test execution.
     * Return Type: void
     */
    @Override
    public void onTestSkipped(ITestResult result) {
        record(result, "SKIP");
    }

    /**
     * Method Name: record
     * Author: Nikitta Kuriakose
     * Description: Writes test execution details into the history CSV file.
     * Return Type: void
     */
    private void record(ITestResult result, String status) {
        String testName = result.getMethod().getMethodName();
        String className = result.getTestClass().getName();
        long durationMs = result.getEndMillis() - result.getStartMillis();
        String exception = (result.getThrowable() != null)
                ? sanitize(result.getThrowable().toString()) : "";
        String dt = LocalDateTime.now().toString();

        String line = String.format("%s,%s,%s,%s,%d,%s,%s%n",
                currentRunId, testName, className, status, durationMs, exception, dt);
        try (FileWriter w = new FileWriter(HISTORY_PATH, true)) {
            w.write(line);
        } catch (IOException e) {
            System.err.println("[ResultCollector] Failed to append history: " + e.getMessage());
        }
    }

    /**
     * Method Name: sanitize
     * Author: Nikitta Kuriakose
     * Description: Cleans up strings to make them safe for CSV format by replacing commas and newlines.
     * Return Type: String
     */
    private String sanitize(String s) {
        return s.replace(",", ";").replace("\n", " ").replace("\r", " ");
    }
}