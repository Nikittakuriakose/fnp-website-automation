package utils;

import java.text.SimpleDateFormat;
import java.util.Date;

import org.apache.log4j.FileAppender;
import org.apache.log4j.Logger;
import org.apache.log4j.PatternLayout;

/**
 * Class Name: LoggerUtil
 * Author: Nikitta Kuriakose
 * Description: Utility class for logging application events using Log4j.
 *              Configures a file appender with timestamped log file names
 *              and provides static methods for different log levels.
 */
public class LoggerUtil {
    
    private static final Logger logger = Logger.getLogger(LoggerUtil.class);

    // Static block initializes the logger configuration when the class is loaded
    static {
        try {
            String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
            String logFileName = "./logs/logfile_" + timestamp + ".log";

            FileAppender fileAppender = new FileAppender(
                new PatternLayout("[%p] %d %c %L - %m%n"),
                logFileName,
                true
            );

            logger.addAppender(fileAppender);
            logger.setLevel(org.apache.log4j.Level.DEBUG); // set default level
        } catch (Exception e) {
            logger.error("Could not initiate logger", e);
        }
    }

    /**
     * Method Name: trace
     * Author: Nikitta Kuriakose
     * Description: Logs a message at TRACE level.
     * Return Type: void
     * Parameters:
     *   - String message: The message to be logged
     */
    public static void trace(String message) {
        logger.trace(message);
    }

    /**
     * Method Name: info
     * Author: Nikitta Kuriakose
     * Description: Logs a message at INFO level.
     * Return Type: void
     * Parameters:
     *   - String message: The message to be logged
     */
    public static void info(String message) {
        logger.info(message);
    }

    /**
     * Method Name: warn
     * Author: Nikitta Kuriakose
     * Description: Logs a message at WARN level.
     * Return Type: void
     * Parameters:
     *   - String message: The message to be logged
     */
    public static void warn(String message) {
        logger.warn(message);
    }

    /**
     * Method Name: debug
     * Author: Nikitta Kuriakose
     * Description: Logs a message at DEBUG level.
     * Return Type: void
     * Parameters:
     *   - String message: The message to be logged
     */
    public static void debug(String message) {
        logger.debug(message);
    }

    /**
     * Method Name: error
     * Author: Nikitta Kuriakose
     * Description: Logs a message at ERROR level.
     * Return Type: void
     * Parameters:
     *   - String message: The message to be logged
     */
    public static void error(String message) {
        logger.error(message);
    }

    /**
     * Method Name: fatal
     * Author: Nikitta Kuriakose
     * Description: Logs a message at FATAL level.
     * Return Type: void
     * Parameters:
     *   - String message: The message to be logged
     */
    public static void fatal(String message) {
        logger.fatal(message);
    }
}