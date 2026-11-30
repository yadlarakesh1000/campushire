package com.campushire.storage;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;

import org.springframework.core.io.FileSystemResource;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Component;

import com.campushire.config.CampusHireProperties;
import com.campushire.exception.ResourceNotFoundException;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Component
public class LocalResumeStorage implements ResumeStorage {

    private final Path root;

    public LocalResumeStorage(CampusHireProperties properties) throws IOException {
        this.root = Path.of(properties.storage().resumeDir()).toAbsolutePath().normalize();   
        Files.createDirectories(root);
        log.info("Resumes are stored in {}", root);
    }

    @Override
    public void save(Long studentId, InputStream content) throws IOException {
        Files.copy(content, fileFor(studentId), StandardCopyOption.REPLACE_EXISTING);         
    }

    @Override
    public Resource load(Long studentId) {
        Path file = fileFor(studentId);
        if (!Files.exists(file)) {
            throw new ResourceNotFoundException("Resume of student", studentId);               
        }
        return new FileSystemResource(file);                                                   
    }

    private Path fileFor(Long studentId) {
        return root.resolve("student-" + studentId + ".pdf");                                  
    }
}