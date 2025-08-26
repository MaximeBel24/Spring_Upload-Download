package com.maxime.filemanagement.controller;

import com.maxime.filemanagement.entity.FileEntity;
import com.maxime.filemanagement.service.FileService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("files")
@RequiredArgsConstructor
public class FileController {

    private final FileService fileService;



    @GetMapping("/all")
    public ResponseEntity<List<FileEntity>> getAllFiles() {
        return ResponseEntity.ok(fileService.getAllFiles());
    }

    @DeleteMapping("/{id}")
    public void deleteFileById(@PathVariable Long id) {
        fileService.deleteFileById(id);
    }

    @GetMapping("/search/{fileName}")
    public ResponseEntity<List<FileEntity>> searchFiles(@PathVariable String fileName) {
        return ResponseEntity.ok(fileService.searchFiles(fileName));
    }
}
