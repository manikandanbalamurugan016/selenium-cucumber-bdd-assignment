package qumua.com;


import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class LoadProp {
    private Properties prop;

    public LoadProp() {
        prop = new Properties();
        try {
            FileInputStream fis = new FileInputStream("src/test/java/TestData/TestData.properties");
            prop.load(fis);
        } catch (IOException e) {
            throw new RuntimeException("Failed to load properties file: " + e.getMessage());
        }
    }

    public String getProperty(String key) {
        return prop.getProperty(key);
    }
}