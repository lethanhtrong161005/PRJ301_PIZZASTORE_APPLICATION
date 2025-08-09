package pizzastore.utils;

import jakarta.servlet.http.Part;
import java.io.File;
import java.io.IOException;
import java.nio.file.Paths;
import java.util.logging.Level;
import java.util.logging.Logger;

public class FileUploadUtils {

    public static final long MAX_FILE_SIZE = 2 * 1024 * 1024; 
    public static final String[] ALLOWED_EXTENSIONS = {".jpg", ".jpeg", ".png", ".gif", ".webp"};
    private static final Logger logger = Logger.getLogger(FileUploadUtils.class.getName());

    public static boolean isValidSize(Part part) {
        return part.getSize() <= MAX_FILE_SIZE;
    }

    public static boolean isAllowedExtension(String fileName) {
        String ext = getFileExtension(fileName);
        for (String allowed : ALLOWED_EXTENSIONS) {
            if (allowed.equalsIgnoreCase(ext)) {
                return true;
            }
        }
        return false;
    }

    public static String getFileExtension(String fileName) {
        int dot = fileName.lastIndexOf(".");
        return (dot >= 0) ? fileName.substring(dot).toLowerCase() : "";
    }

    public static String generateUniqueFileName(String originalFileName) {
        String extension = getFileExtension(originalFileName);
        String baseName = originalFileName.substring(0, originalFileName.lastIndexOf(".")).replaceAll("[^a-zA-Z0-9\\-_]", "_");
        return baseName + "-" + System.currentTimeMillis() + extension;
    }

    public static String saveImageToWebFolder(Part part, String uploadDirPath) {
        if (part == null || part.getSize() == 0) {
            logger.warning("No file uploaded.");
            return null;
        }

        String originalFileName = Paths.get(part.getSubmittedFileName()).getFileName().toString();
        String uniqueFileName = generateUniqueFileName(originalFileName);

        File uploadDir = new File(uploadDirPath);
        if (!uploadDir.exists()) {
            boolean created = uploadDir.mkdirs();
            if (!created) {
                logger.severe("Could not create upload directory: " + uploadDirPath);
                return null;
            }
            logger.info("Created upload directory: " + uploadDir.getAbsolutePath());
        }

        File savedFile = new File(uploadDir, uniqueFileName);

        try {
            part.write(savedFile.getAbsolutePath());
            logger.info("Image saved to: " + savedFile.getAbsolutePath());
            return uniqueFileName;
        } catch (IOException e) {
            logger.log(Level.SEVERE, "Failed to save image: " + savedFile.getAbsolutePath(), e);
            return null;
        }
    }

}
