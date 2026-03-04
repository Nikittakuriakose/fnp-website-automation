package utils;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

/**
 * Class Name: ConfigReaderUtil
 * Author: Nikitta Kuriakose
 * Description: Utility class for reading configuration properties from the config.properties file.
 *              Provides a static method to retrieve property values by key.
 */
public class ConfigReaderUtil {
    private static Properties properties = new Properties();

    // Static block to load properties when the class is initialized
    static {
        try {
            FileInputStream fis = new FileInputStream("./config/config.properties");
            properties.load(fis);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /**
     * Method Name: getProperty
     * Author: Nikitta Kuriakose
     * Description: Retrieves the value of a property from the loaded configuration file.
     * Return Type: String
     * Parameters:
     *   - String key: The property key whose value needs to be fetched
     */
    public static String getProperty(String key) {
        return properties.getProperty(key);
    }
}