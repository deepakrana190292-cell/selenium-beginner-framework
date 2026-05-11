package utilities;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ConfigReader {

    static Properties prop;

    static {

        try {

            // Build path from user.dir to be robust across IDEs/working directories
            String userDir = System.getProperty("user.dir");
            String configPath = userDir + File.separator + "src" + File.separator + "test" + File.separator + "resources" + File.separator + "config.properties";

            FileInputStream fis = new FileInputStream(configPath);

            prop = new Properties();

            prop.load(fis);

        } catch (IOException e) {

            e.printStackTrace();
        }
    }

    public static String getProperty(String key) {

        return prop.getProperty(key);
    }
}