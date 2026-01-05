package com.example.employeeapp.controller;

import com.example.employeeapp.entity.FileEntity;
import com.example.employeeapp.repository.FileRepository;
import com.example.employeeapp.service.FileService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

@RestController
@RequestMapping("/files")
@CrossOrigin(origins = "http://localhost:5173")
public class FileController {
@Autowired
private FileRepository fileRepository;
    @Autowired
    private FileService fileService;

    @PostMapping("/upload")
    public ResponseEntity<String> uploadFile(
            @RequestParam("file") MultipartFile file) throws IOException {

        fileService.saveFile(file);
        return ResponseEntity.ok("File uploaded successfully");
    }
    @GetMapping("/files/{id}")
    public FileEntity listFiles(@PathVariable Long id) {
        return fileService.getFile(id);
    }
    @GetMapping("/file/{id}")
    public ResponseEntity<byte[]> getImage(@PathVariable Long id) {

        FileEntity file = fileRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("File not found"));

        return ResponseEntity.ok()
                .contentType(MediaType.parseMediaType(file.getFileType()))
                .body(file.getData());
    }

}