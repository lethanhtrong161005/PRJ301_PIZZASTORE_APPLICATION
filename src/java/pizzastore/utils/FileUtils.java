package pizzastore.utils;

import jakarta.servlet.ServletContext;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;

public class FileUtils {

    public static String readHtmlTemplate(String path) {
        StringBuilder content = new StringBuilder();
        try {
            ServletContext context = AppContextListener.getContext();
            if (context == null) {
                throw new RuntimeException("ServletContext is not initialized");
            }

            InputStream is = context.getResourceAsStream(path);
            if (is == null) {
                throw new RuntimeException("Template file not found at: " + path);
            }

            BufferedReader br = new BufferedReader(new InputStreamReader(is, StandardCharsets.UTF_8));
            String line;
            while ((line = br.readLine()) != null) {
                content.append(line).append("\n");
            }
            br.close();
        } catch (Exception e) {
            throw new RuntimeException("Failed to read HTML template: " + e.getMessage(), e);
        }
        return content.toString();
    }

}
