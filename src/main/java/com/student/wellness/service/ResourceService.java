package com.student.wellness.service;

import com.student.wellness.dto.ResourceRequest;
import com.student.wellness.dto.ResourceResponse;
import com.student.wellness.exception.NotFoundException;
import com.student.wellness.model.Resource;
import com.student.wellness.repository.ResourceRepository;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import org.springframework.stereotype.Service;

@Service
public class ResourceService {

    private final ResourceRepository resourceRepository;

    public ResourceService(ResourceRepository resourceRepository) {
        this.resourceRepository = resourceRepository;
    }

    public List<ResourceResponse> getAllResources() {
        return resourceRepository.findAll().stream().map(this::toResponse).collect(Collectors.toList());
    }

    public Optional<Resource> getResourceById(Long id) {
        return resourceRepository.findById(id);
    }

    public ResourceResponse getResourceResponseById(Long id) {
        Resource resource = resourceRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Resource not found with id: " + id));
        return toResponse(resource);
    }

    public ResourceResponse createResource(ResourceRequest req) {
        Resource resource = new Resource();
        resource.setTitle(req.getTitle());
        resource.setDescription(req.getDescription());
        resource.setType(req.getType());
        return toResponse(resourceRepository.save(resource));
    }

    public void deleteResource(Long id) {
        if (!resourceRepository.existsById(id)) {
            throw new NotFoundException("Resource not found with id: " + id);
        }
        resourceRepository.deleteById(id);
    }

    public ResourceResponse updateResource(Long id, ResourceRequest req) {
        Resource saved = resourceRepository.findById(id)
                .map(existingResource -> {
                    existingResource.setTitle(req.getTitle());
                    existingResource.setDescription(req.getDescription());
                    existingResource.setType(req.getType());
                    return resourceRepository.save(existingResource);
                })
                .orElseThrow(() -> new NotFoundException("Resource not found with id: " + id));
        return toResponse(saved);
    }

    private ResourceResponse toResponse(Resource resource) {
        return new ResourceResponse(resource.getId(), resource.getTitle(), resource.getDescription(), resource.getType());
    }
}
