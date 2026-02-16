package commons.properties;

import commons.start.StartParameters;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class SetupProperties {

    private static final String PROPERTIES_FILE = "automation.properties";

    public static void setConfig(StartParameters params) throws IOException {
        Properties properties = loadProperties();
        params.setProps(properties);
    }

    private static Properties loadProperties() throws IOException {
        Properties properties = new Properties();

        try (InputStream inputStream =
                     SetupProperties.class
                             .getClassLoader()
                             .getResourceAsStream(PROPERTIES_FILE)) {

            if (inputStream == null) {
                throw new IOException("Arquivo automation.properties não encontrado no classpath.");
            }

            properties.load(inputStream);
        }

        return properties;
    }
}
