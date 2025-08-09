package pizzastore.services;

import jakarta.servlet.http.Part;
import java.nio.file.Paths;

import pizzastore.dto.response.BaseResponse;
import pizzastore.utils.FileUploadUtils;

public class FileUploadService implements I_FileUploadService {

    @Override
    public BaseResponse<String> uploadProductImage(Part imagePart, String realPathToImages) {
        BaseResponse<String> response = new BaseResponse<>();

        if (imagePart == null || imagePart.getSize() == 0) {
            return response.buildErrorResponse("No image file uploaded.");
        }

        String originalFileName = Paths.get(imagePart.getSubmittedFileName()).getFileName().toString();

        if (!FileUploadUtils.isAllowedExtension(originalFileName)) {
            return response.buildErrorResponse("Only JPG, PNG, GIF, or WEBP formats are allowed.");
        }

        if (!FileUploadUtils.isValidSize(imagePart)) {
            return response.buildErrorResponse("Image size must be less than 2MB.");
        }

        String savedFileName = FileUploadUtils.saveImageToWebFolder(imagePart, realPathToImages);

        if (savedFileName == null) {
            return response.buildErrorResponse("Failed to save image. See server logs for details.");
        }

        response.setSuccess(true);
        response.setData(savedFileName);
        response.addMessage("Image uploaded successfully.");
        return response;
    }

}
