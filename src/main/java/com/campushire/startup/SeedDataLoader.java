package com.campushire.startup;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.UncheckedIOException;
import java.nio.charset.StandardCharsets;
import java.time.Clock;
import java.time.Instant;

import org.springframework.context.annotation.Profile;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Component;
import org.springframework.util.unit.DataSize;

import com.campushire.config.CampusHireProperties;
import com.campushire.entity.Job;
import com.campushire.repository.JobRepository;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import lombok.extern.slf4j.Slf4j;


@Component
@Slf4j 
@Profile ("!prod")
public class SeedDataLoader {
    private final JobRepository jobRepository;
    private final Clock clock;
    private final Resource jobFiles;
    private final DataSize maxFileSize;

    public SeedDataLoader(JobRepository jobRepository, Clock clock, CampusHireProperties properties) {
        this.jobRepository = jobRepository;
        this.clock = clock;
        this.jobFiles=properties.seed().jobsFile();
        this.maxFileSize=properties.seed().maxFileSize();
    }

    @PostConstruct
    void seed() {
        if (jobRepository.count() > 0) {
            log.info("Seed skipped: {} jobs already present", jobRepository.count());
            return;
        }
        if(!jobFiles.exists()){
            throw new IllegalStateException("seed file not found"+jobFiles.getDescription());
        }
        int saved =0;
        try (BufferedReader reader = new BufferedReader(new InputStreamReader(jobFiles.getInputStream(), StandardCharsets.UTF_8))){
                          if (jobFiles.contentLength() > maxFileSize.toBytes()) {   
                  throw new IllegalStateException("seed file is larger than " + maxFileSize);
              }
              reader.readLine();
              String line;
              while ((line=reader.readLine())!=null) {
                       if(line.isBlank()) continue;
                    String[] c = line.split(",");
                    jobRepository.save(new Job(null,c[0].trim(),c[1].trim(),c[2].trim(),Double.parseDouble((c[3].trim()))));
                    saved++;
              }
            }
              catch(IOException e){
                 throw new UncheckedIOException("could not read"+jobFiles.getDescription(),e);
              }
               log.info("Seeded {} jobs from {} at {}", saved, jobFiles.getDescription(), Instant.now(clock));
        }
    
    

    @PreDestroy
    void report() {
       log.info("Shutting down, jobs in DB: {}", jobRepository.count());     
    }
}
