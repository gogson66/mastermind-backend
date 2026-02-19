package com.mastermind.model;

import com.mastermind.model.dto.ModelDtos;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/models")
@RequiredArgsConstructor
public class ModelController {

    private final ModelService modelService;

    @PostMapping
    public ResponseEntity<ModelDtos.ModelDto> createModel(
            @Valid @RequestBody ModelDtos.CreateModelRequest request) {
        return ResponseEntity.ok(modelService.createModel(request));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ModelDtos.ModelDto> getModel(@PathVariable Long id) {
        return ResponseEntity.ok(modelService.getModel(id));
    }

    @GetMapping("/search")
    public ResponseEntity<List<ModelDtos.ModelDto>> searchModels(
            @RequestParam String q) {
        return ResponseEntity.ok(modelService.searchModels(q));
    }
}
