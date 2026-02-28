package com.backend_journey.hospitalsphere.service.impl;

import com.backend_journey.hospitalsphere.GlobalException.ResourceNotFoundException;
import com.backend_journey.hospitalsphere.entity.Bed;
import com.backend_journey.hospitalsphere.enumPack.BedType;
import com.backend_journey.hospitalsphere.repo.BedRepository;
import com.backend_journey.hospitalsphere.requestDto.BedRequest;
import com.backend_journey.hospitalsphere.responseDto.BedResponse;
import com.backend_journey.hospitalsphere.service.BedService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class BedServiceImpl implements BedService {

    private final BedRepository bedRepository;

    @Override
    public BedResponse create(BedRequest request) {
        if (bedRepository.existsByBedNumber(request.getBedNumber())) {
            throw new ResourceNotFoundException("Bed already exists with number: " + request.getBedNumber());
        }
        Bed bed = new Bed();
        bed.setBedNumber(request.getBedNumber());
        bed.setBedType(request.getBedType());
        bed.setWard(request.getWard());
        bed.setIsOccupied(false);
        return mapToResponse(bedRepository.save(bed));
    }

    @Override
    public BedResponse getById(Long id) {
        return mapToResponse(bedRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Bed not found with id: " + id)));
    }

    @Override
    public List<BedResponse> getAll() {
        return bedRepository.findAll().stream()
                .map(this::mapToResponse).collect(Collectors.toList());
    }

    @Override
    public List<BedResponse> getAvailableBeds() {
        return bedRepository.findByIsOccupied(false).stream()
                .map(this::mapToResponse).collect(Collectors.toList());
    }

    @Override
    public List<BedResponse> getByType(BedType bedType) {
        return bedRepository.findByBedType(bedType).stream()
                .map(this::mapToResponse).collect(Collectors.toList());
    }

    @Override
    public List<BedResponse> getAvailableByType(BedType bedType) {
        return bedRepository.findByBedTypeAndIsOccupied(bedType, false).stream()
                .map(this::mapToResponse).collect(Collectors.toList());
    }

    @Override
    public BedResponse update(Long id, BedRequest request) {
        Bed bed = bedRepository.findById(id)
                .orElseThrow(() -> new  ResourceNotFoundException("Bed not found with id: " + id));
        bed.setBedNumber(request.getBedNumber());
        bed.setBedType(request.getBedType());
        bed.setWard(request.getWard());
        return mapToResponse(bedRepository.save(bed));
    }

    @Override
    public BedResponse markOccupied(Long id) {
        Bed bed = bedRepository.findById(id)
                .orElseThrow(() -> new  ResourceNotFoundException("Bed not found with id: " + id));
        if (Boolean.TRUE.equals(bed.getIsOccupied())) {
            throw new  ResourceNotFoundException("Bed is already occupied: " + bed.getBedNumber());
        }
        bed.setIsOccupied(true);
        return mapToResponse(bedRepository.save(bed));
    }

    @Override
    public BedResponse markAvailable(Long id) {
        Bed bed = bedRepository.findById(id)
                .orElseThrow(() -> new  ResourceNotFoundException("Bed not found with id: " + id));
        if (Boolean.FALSE.equals(bed.getIsOccupied())) {
            throw new  ResourceNotFoundException("Bed is already available: " + bed.getBedNumber());
        }
        bed.setIsOccupied(false);
        return mapToResponse(bedRepository.save(bed));
    }

    @Override
    public void delete(Long id) {
        if (!bedRepository.existsById(id)) {
            throw new  ResourceNotFoundException("Bed not found with id: " + id);
        }
        bedRepository.deleteById(id);
    }

    private BedResponse mapToResponse(Bed b) {
        BedResponse response = new BedResponse();
        response.setBedId(b.getBedId());
        response.setBedNumber(b.getBedNumber());
        response.setBedType(b.getBedType().name());
        response.setWard(b.getWard());
        response.setIsOccupied(b.getIsOccupied());
        return response;
    }
}