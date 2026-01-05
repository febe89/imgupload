package com.example.employeeapp.service;

import com.example.employeeapp.entity.FileEntity;
import com.example.employeeapp.repository.FileRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

@Service
public class FileService {

    @Autowired
    private FileRepository fileRepository;

    public FileEntity saveFile(
            MultipartFile file) throws IOException {
        FileEntity entity = new FileEntity();
        entity.setFileName(file.getOriginalFilename());
        entity.setFileType(file.getContentType());
        entity.setData(file.getBytes());

        return fileRepository.save(entity);
    }

    public FileEntity getFile(Long id) {
        return fileRepository.findById(id).orElseThrow();
    }
}

