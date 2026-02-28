package com.backend_journey.hospitalsphere.service.impl;

import com.backend_journey.hospitalsphere.GlobalException.ResourceNotFoundException;
import com.backend_journey.hospitalsphere.entity.DiagnosisCentre;
import com.backend_journey.hospitalsphere.enumPack.CentreType;
import com.backend_journey.hospitalsphere.repo.DiagnosisCentreRepository;
import com.backend_journey.hospitalsphere.requestDto.DiagnosisCentreRequest;
import com.backend_journey.hospitalsphere.responseDto.DiagnosisCentreResponse;
import com.backend_journey.hospitalsphere.service.DiagnosisCentreService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class DiagnosisCentreServiceImpl implements DiagnosisCentreService {

    private final DiagnosisCentreRepository diagnosisCentreRepository;

    @Override
    public DiagnosisCentreResponse create(DiagnosisCentreRequest request) {
        if (diagnosisCentreRepository.existsByCentreType(request.getCentreType())) {
            throw new ResourceNotFoundException("Diagnosis centre already exists: " + request.getCentreType());
        }
        DiagnosisCentre centre = new DiagnosisCentre();
        centre.setCentreType(request.getCentreType());
        centre.setLocation(request.getLocation());
        centre.setContact(request.getContact());
        return mapToResponse(diagnosisCentreRepository.save(centre));
    }

    @Override
    public DiagnosisCentreResponse getById(Long id) {
        return mapToResponse(diagnosisCentreRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Diagnosis centre not found with id: " + id)));
    }

    @Override
    public DiagnosisCentreResponse getByType(CentreType centreType) {
        return mapToResponse(diagnosisCentreRepository.findByCentreType(centreType)
                .orElseThrow(() -> new ResourceNotFoundException("Diagnosis centre not found: " + centreType)));
    }

    @Override
    public List<DiagnosisCentreResponse> getAll() {
        return diagnosisCentreRepository.findAll().stream()
                .map(this::mapToResponse).collect(Collectors.toList());
    }

    @Override
    public DiagnosisCentreResponse update(Long id, DiagnosisCentreRequest request) {
        DiagnosisCentre centre = diagnosisCentreRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Diagnosis centre not found with id: " + id));
        centre.setLocation(request.getLocation());
        centre.setContact(request.getContact());
        return mapToResponse(diagnosisCentreRepository.save(centre));
    }

    @Override
    public void delete(Long id) {
        if (!diagnosisCentreRepository.existsById(id)) {
            throw new ResourceNotFoundException("Diagnosis centre not found with id: " + id);
        }
        diagnosisCentreRepository.deleteById(id);
    }

    private DiagnosisCentreResponse mapToResponse(DiagnosisCentre dc) {
        DiagnosisCentreResponse response = new DiagnosisCentreResponse();
        response.setCentreId(dc.getCentreId());
        response.setCentreType(dc.getCentreType().name());
        response.setLocation(dc.getLocation());
        response.setContact(dc.getContact());
        response.setCreatedAt(dc.getCreatedAt());
        return response;
    }
}