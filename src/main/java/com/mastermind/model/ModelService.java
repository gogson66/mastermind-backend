package com.mastermind.model;

import com.mastermind.exception.ResourceNotFoundException;
import com.mastermind.model.dto.ModelDtos;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ModelService {

    private final ModelRepository modelRepository;

    public ModelDtos.ModelDto createModel(ModelDtos.CreateModelRequest request) {
        var model = Model.builder()
                .name(request.getName())
                .onlyfansUsername(request.getOnlyfansUsername())
                .profileImageUrl(request.getProfileImageUrl())
                .description(request.getDescription())
                .build();

        modelRepository.save(model);
        return mapToDto(model);
    }

    public ModelDtos.ModelDto getModel(Long id) {
        var model = modelRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Model nije pronađen"));
        return mapToDto(model);
    }

    public List<ModelDtos.ModelDto> searchModels(String query) {
        return modelRepository.findByNameContainingIgnoreCase(query)
                .stream()
                .map(this::mapToDto)
                .toList();
    }

    private ModelDtos.ModelDto mapToDto(Model model) {
        return ModelDtos.ModelDto.builder()
                .id(model.getId())
                .name(model.getName())
                .onlyfansUsername(model.getOnlyfansUsername())
                .profileImageUrl(model.getProfileImageUrl())
                .description(model.getDescription())
                .build();
    }
}
