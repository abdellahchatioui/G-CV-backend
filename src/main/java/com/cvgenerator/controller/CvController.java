package com.cvgenerator.controller;

import com.cvgenerator.model.CvData;
import com.cvgenerator.service.CvService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/cv")
public class CvController {
    
    @Autowired
    private CvService cvService;

    @PostMapping("/generate-pdf")
    public ResponseEntity<?> generatePdf(@Valid @RequestBody CvData cvData) {
        try {
            byte[] pdfBytes = cvService.generatePdf(cvData);
            
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_PDF);
            headers.setContentDispositionFormData("attachment", "cv.pdf");
            headers.setContentLength(pdfBytes.length);
            
            
            return new ResponseEntity<>(pdfBytes, headers, HttpStatus.OK);
        } catch (Exception e) {
        
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("{\"error\": \"" + e.getMessage() + "\"}");
        }
    }

    @PostMapping("/generate-html")
    public ResponseEntity<?> generateHtml(@Valid @RequestBody CvData cvData) {
        try {
            String html = cvService.generateHtml(cvData);
            return new ResponseEntity<>(html, HttpStatus.OK);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("{\"error\": \"" + e.getMessage() + "\"}");
        }
    }
}
