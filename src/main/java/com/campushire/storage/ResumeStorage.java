package com.campushire.storage;


import java.io.IOException;
import java.io.InputStream;

import org.springframework.core.io.Resource;

public interface ResumeStorage {

    void save(Long studentId, InputStream content) throws IOException; 
    Resource load(Long studentId);
}
