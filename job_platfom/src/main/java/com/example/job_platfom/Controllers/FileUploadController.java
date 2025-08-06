package com.example.job_platfom.Controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

@RestController
@RequestMapping("/api/file-upload")
public class FileUploadController {
    @Autowired
    private com.example.job_platfom.Services.FileUploadService fileUploadService;

    @PostMapping("/resume")
    public ResponseEntity<String> uploadResume(@RequestParam("file") MultipartFile file) throws IOException {
        String response = fileUploadService.uploadFile(file,"resume");
        return ResponseEntity.ok(response);
    }

   @PostMapping("/image")
    public ResponseEntity<String> uploadImage(@RequestParam("file") MultipartFile file)throws IOException {
        String response = fileUploadService.uploadFile(file,"certificate");
        return ResponseEntity.ok(response);
    }
    @PostMapping("/invoice")
    public ResponseEntity<String> uploadInvoice(@RequestParam("file") MultipartFile file) throws IOException {
        String response = fileUploadService.uploadFile(file,"invoice");
        return ResponseEntity.ok(response);
    }


}
