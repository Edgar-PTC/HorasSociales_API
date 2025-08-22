package API_SHMS.API_Expo.Controller;

import API_SHMS.API_Expo.Services.CloudinaryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.Arrays;
import java.util.Map;

@RestController
@RequestMapping("/apiCloudinary")
@CrossOrigin
public class CloudinaryController {

    @Autowired
    private final CloudinaryService service;

    public CloudinaryController(CloudinaryService service) {
        this.service = service;
    }

    @PostMapping("/uploadImage")
    public ResponseEntity<?> uploadImage(@RequestParam("image")MultipartFile file){
        try {
            String imageURL = service.uploadImage(file);
            if (imageURL == null){
                return ResponseEntity.badRequest().body(Map.of(
                        "status", "Insercion fallida",
                        "errorType", "VALIDATION_ERROR",
                        "message", "La imagen no se pudo insertar"
                ));
            }
            return ResponseEntity.ok(Map.of(
                    "status", "success",
                    "data", imageURL
            ));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(Map.of(
                    "status", "error",
                    "message", "Error no controlado al intentar subir una imagen a la nube",
                    "detail", e.toString(),
                    "stackTrace", Arrays.toString(e.getStackTrace())
            ));
        }
    }

    @PostMapping("/uploadImageToFolder")
    public ResponseEntity<?> uploadImageToFolder(
            @RequestParam("image")MultipartFile file,
            @RequestParam String folder
    ){
        try {
            String imageURL = service.uploadImage(file, folder);
            if (imageURL == null){
                return ResponseEntity.badRequest().body(Map.of(
                        "status", "Insercion fallida",
                        "errorType", "VALIDATION_ERROR",
                        "message", "La imagen no se pudo insertar"
                ));
            }
            return ResponseEntity.ok(Map.of(
                    "status", "success",
                    "data", imageURL
            ));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(Map.of(
                    "status", "error",
                    "message", "Error no controlado al intentar subir una imagen a la nube",
                    "detail", e.toString(),
                    "stackTrace", Arrays.toString(e.getStackTrace())
            ));
        }
    }
}
