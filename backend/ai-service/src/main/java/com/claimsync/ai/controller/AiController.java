package com.claimsync.ai.controller;

import com.claimsync.ai.dto.ClassifyRequest;
import com.claimsync.ai.dto.ClassifyResponse;
import com.claimsync.ai.service.AiService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/ai")
@RequiredArgsConstructor
public class AiController {

    private final AiService aiService;

    @PostMapping("/classify")
    public ResponseEntity<ClassifyResponse> classifyClaim(@RequestBody ClassifyRequest request) {
        return ResponseEntity.ok(aiService.classifyClaim(request));
    }
}
