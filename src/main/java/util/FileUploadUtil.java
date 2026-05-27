package util;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.Part;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class FileUploadUtil {

    private static final String[] ALLOWED_TYPES = {
        "image/jpeg", "image/png", "image/gif", "video/mp4"
    };

    public static class UploadResult {
        public Map<String, String> fields = new HashMap<>();
        public String savedFileName;
        public String errorMessage;
    }

    public static UploadResult processUpload(HttpServletRequest request, String uploadDir) {
        UploadResult result = new UploadResult();

        try {
            // Lấy các field text
            for (Part part : request.getParts()) {
                String name = part.getName();
                if (part.getSubmittedFileName() == null || part.getSubmittedFileName().isEmpty()) {
                    // Là field text thường
                    String value = new String(part.getInputStream().readAllBytes(), "UTF-8");
                    result.fields.put(name, value);
                } else {
                    // Là file upload
                    String originalName = part.getSubmittedFileName();
                    if (originalName == null || originalName.isEmpty()) continue;

                    String contentType = part.getContentType();
                    if (!isAllowedType(contentType)) {
                        result.errorMessage = "Loại file không được phép: " + contentType;
                        continue;
                    }

                    String ext = "";
                    int dotIdx = originalName.lastIndexOf('.');
                    if (dotIdx >= 0) ext = originalName.substring(dotIdx);

                    String newName = UUID.randomUUID().toString() + ext;

                    File dir = new File(uploadDir);
                    if (!dir.exists()) dir.mkdirs();

                    try (InputStream in = part.getInputStream()) {
                        Files.copy(in, Paths.get(uploadDir, newName),
                                StandardCopyOption.REPLACE_EXISTING);
                    }
                    result.savedFileName = newName;
                }
            }
        } catch (Exception e) {
            result.errorMessage = "Lỗi upload: " + e.getMessage();
            e.printStackTrace();
        }

        return result;
    }

    private static boolean isAllowedType(String contentType) {
        if (contentType == null) return false;
        for (String type : ALLOWED_TYPES) {
            if (contentType.startsWith(type)) return true;
        }
        return false;
    }
}
