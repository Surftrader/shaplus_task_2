package ua.com.poseal.multiplication.table.loader;

import ua.com.poseal.multiplication.table.App;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.util.Objects;
import java.util.Properties;

import static ua.com.poseal.multiplication.table.util.AppConstant.PROPERTY_FILE;
import static ua.com.poseal.multiplication.table.util.AppConstant.PROPERTY_FOLDER;

public class Loader {
    public Properties getFileProperties() {
        Properties properties = new Properties();
        File file = new File(PROPERTY_FOLDER + File.separator + PROPERTY_FILE);
        if (file.exists()) {
            downloadExternalProperties(properties, file);
        } else {
            downloadInternalProperties(properties);
        }
        return properties;
    }

    public void downloadExternalProperties(Properties properties, File file) {
        try (InputStream is = new FileInputStream(file)) {
            Reader reader = new InputStreamReader(is, StandardCharsets.UTF_8);
            properties.load(reader);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void downloadInternalProperties(Properties properties) {
        try (InputStream is = App.class.getClassLoader().getResourceAsStream(PROPERTY_FILE)) {
            Reader reader = new InputStreamReader(Objects.requireNonNull(is), StandardCharsets.UTF_8);
            properties.load(reader);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public Properties getSystemProperties() {
        return System.getProperties();
    }
}
