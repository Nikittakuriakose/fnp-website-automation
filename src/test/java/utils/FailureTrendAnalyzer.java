package utils;

import java.io.*;
import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

/**
 * Class Name: FailureTrendAnalyzer
 * Author: Nikitta Kuriakose
 * Description: Analyzes test execution history to compute failure trends and generates CSV/HTML summaries.
 */
public class FailureTrendAnalyzer {

    private static final String HISTORY_PATH =
            System.getProperty("user.dir") + "/reports/history.csv";
    private static final String SUMMARY_CSV_PATH =
            System.getProperty("user.dir") + "/reports/failure_trend_summary.csv";
    private static final String SUMMARY_HTML_PATH =
            System.getProperty("user.dir") + "/reports/failure_trend_summary.html";

    public static class TestStats {
        String testKey; 
        int totalRuns = 0;
        int failCount = 0;
        int passCount = 0;
        int skipCount = 0;
        String lastFailureRunId = "";
        LocalDateTime lastFailureTime = null;

        /**
         * Method Name: failureRate
         * Author: Nikitta Kuriakose
         * Description: Calculates the percentage of failed runs out of total runs.
         * Return Type: double
         */
        double failureRate() {
            return totalRuns == 0 ? 0.0 : (failCount * 100.0 / totalRuns);
        }
    }

    /**
     * Method Name: computeStats
     * Author: Nikitta Kuriakose
     * Description: Reads the history file and computes statistics for each test.
     * Return Type: Map<String, TestStats>
     */
    public static Map<String, TestStats> computeStats() throws Exception {
        Map<String, TestStats> statsMap = new HashMap<>();
        File f = new File(HISTORY_PATH);
        if (!f.exists()) {
            System.err.println("[FailureTrendAnalyzer] No history.csv found at " + HISTORY_PATH);
            return statsMap;
        }

        try (BufferedReader br = new BufferedReader(new FileReader(f))) {
            String header = br.readLine();
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",", -1);
                if (parts.length < 7) continue;

                String runId     = parts[0];
                String testName  = parts[1];
                String className = parts[2];
                String status    = parts[3];
                String dtStr     = parts[6];

                String key = className + "#" + testName;
                TestStats ts = statsMap.getOrDefault(key, new TestStats());
                ts.testKey = key;
                ts.totalRuns++;

                switch (status) {
                    case "PASS": ts.passCount++; break;
                    case "FAIL":
                        ts.failCount++;
                        ts.lastFailureRunId = runId;
                        try { ts.lastFailureTime = LocalDateTime.parse(dtStr); } catch (Exception ignored) {}
                        break;
                    case "SKIP": ts.skipCount++; break;
                    default: break;
                }
                statsMap.put(key, ts);
            }
        }
        return statsMap;
    }

    /**
     * Method Name: sortByFailureRate
     * Author: Nikitta Kuriakose
     * Description: Sorts test statistics by failure rate in descending order.
     * Return Type: List<TestStats>
     */
    public static List<TestStats> sortByFailureRate(Map<String, TestStats> statsMap) {
        return statsMap.values().stream()
                .sorted(Comparator.comparingDouble(TestStats::failureRate).reversed()
                        .thenComparing(ts -> -ts.totalRuns))
                .collect(Collectors.toList());
    }

    /**
     * Method Name: writeCsvSummary
     * Author: Nikitta Kuriakose
     * Description: Writes the failure trend summary into a CSV file.
     * Return Type: void
     */
    public static void writeCsvSummary(List<TestStats> list) throws Exception {
        try (PrintWriter pw = new PrintWriter(new FileWriter(SUMMARY_CSV_PATH))) {
            pw.println("testKey,totalRuns,failCount,passCount,skipCount,failureRate,lastFailureRunId,lastFailureTime");
            for (TestStats ts : list) {
                pw.printf("%s,%d,%d,%d,%d,%.2f,%s,%s%n",
                        ts.testKey, ts.totalRuns, ts.failCount, ts.passCount, ts.skipCount,
                        ts.failureRate(),
                        ts.lastFailureRunId,
                        ts.lastFailureTime != null ? ts.lastFailureTime : "");
            }
        }
        System.out.println("[FailureTrendAnalyzer] CSV summary written: " + SUMMARY_CSV_PATH);
    }

    /**
     * Method Name: writeHtmlSummary
     * Author: Nikitta Kuriakose
     * Description: Writes the failure trend summary into an HTML file with styled formatting.
     * Return Type: void
     */
    public static void writeHtmlSummary(List<TestStats> list, int topN) throws Exception {
        StringBuilder sb = new StringBuilder();
        sb.append("<html><head><meta charset='UTF-8'>")
          .append("<title>Failure Trend Summary</title>")
          .append("<style>")
          .append("body{font-family:Arial,Helvetica,sans-serif;background:#121212;color:#eee;padding:20px;}")
          .append("table{border-collapse:collapse;width:100%;margin-top:10px;}")
          .append("th,td{border:1px solid #444;padding:8px;text-align:left;}")
          .append("th{background:#1f1f1f;}")
          .append("tr:nth-child(even){background:#181818;}")
          .append(".ok{color:#8bc34a;} .warn{color:#ff9800;} .bad{color:#f44336;}")
          .append("</style></head><body>")
          .append("<h2>Failure Trend Summary (Top ").append(topN).append(")</h2>")
          .append("<table>")
          .append("<tr>")
          .append("<th>Test</th><th>Total Runs</th><th>Fail</th><th>Pass</th><th>Skip</th>")
          .append("<th>Failure Rate (%)</th><th>Last Failure RunId</th><th>Last Failure Time</th>")
          .append("</tr>");

        int count = 0;
        for (TestStats ts : list) {
            if (count++ == topN) break;
            String rateClass = ts.failureRate() >= 50 ? "bad" : (ts.failureRate() >= 20 ? "warn" : "ok");
            sb.append("<tr>")
              .append("<td>").append(ts.testKey).append("</td>")
              .append("<td>").append(ts.totalRuns).append("</td>")
              .append("<td>").append(ts.failCount).append("</td>")
              .append("<td>").append(ts.passCount).append("</td>")
              .append("<td>").append(ts.skipCount).append("</td>")
              .append("<td class='").append(rateClass).append("'>")
              .append(String.format("%.2f", ts.failureRate())).append("</td>")
              .append("<td>").append(ts.lastFailureRunId != null ? ts.lastFailureRunId : "").append("</td>")
              .append("<td>").append(ts.lastFailureTime != null ? ts.lastFailureTime : "").append("</td>")
              .append("</tr>");
        }
        sb.append("</table></body></html>");

        try (PrintWriter pw = new PrintWriter(new FileWriter(SUMMARY_HTML_PATH))) {
            pw.print(sb.toString());
        }
        System.out.println("[FailureTrendAnalyzer] HTML summary written: " + SUMMARY_HTML_PATH);
    }

    /**
     * Method Name: analyzeAndWrite
     * Author: Nikitta Kuriakose
     * Description: Generates both CSV and HTML summaries by analyzing test history.
     * Return Type: void
     */
    public static void analyzeAndWrite() {
        try {
            Map<String, TestStats> stats = computeStats();
            List<TestStats> list = sortByFailureRate(stats);
            writeCsvSummary(list);
            writeHtmlSummary(list, 20);
        } catch (Exception e) {
            System.err.println("[FailureTrendAnalyzer] Failed: " + e.getMessage());
            e.printStackTrace();
        }
    }
}