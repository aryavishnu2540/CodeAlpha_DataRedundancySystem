package com.codealpha.dataredundancy;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/data")
public class DataController {

    @Autowired
    private CustomerRepository repository;

    @PostMapping("/upload")
    public ResponseEntity<String> uploadData(@RequestBody CustomerData newData) {
        
        // Step 1: Validation Mechanism - Extract and verify incoming field against existing data
        if (repository.existsByEmail(newData.getEmail())) {
            
            // Step 2: Classify as redundant and block insertion
            return ResponseEntity.status(HttpStatus.CONFLICT)
                    .body("Redundancy Detected: A record containing the email '" + newData.getEmail() + "' already exists in the cloud database.");
        }

        // Step 3: Append only unique and verified entries
        repository.save(newData);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body("Success: Data unique verification passed. Record saved to Azure cloud database.");
    }
}