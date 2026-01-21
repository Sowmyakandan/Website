package com.app.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.app.dto.StaffingRequestCreateDTO;
import com.app.dto.StaffingRequestResponseDTO;
import com.app.entity.StaffingRequest;
import com.app.entity.StaffingRequest.RequestStatus;
import com.app.repository.StaffingRequestRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class StaffingRequestServiceImpl implements StaffingRequestService {

    private final StaffingRequestRepository repository;
    private final EmailService emailService;   // ✅ Inject Email Service

    @Override
    public StaffingRequestResponseDTO create(StaffingRequestCreateDTO dto) {

        // ✅ Duplicate Check (email + phone)
        boolean exists = repository.existsByEmailAndPhoneNumber(dto.getEmail(), dto.getPhoneNumber());
        if (exists) {
            throw new RuntimeException("Duplicate request: This Email and Phone number already submitted.");
        }

        StaffingRequest request = StaffingRequest.builder()
                .fullName(dto.getFullName())
                .email(dto.getEmail())
                .companyName(dto.getCompanyName())
                .phoneNumber(dto.getPhoneNumber())
                .staffingNeeds(dto.getStaffingNeeds())
                .status(RequestStatus.NEW)
                .build();

        StaffingRequest saved = repository.save(request);

        // ✅ Send mail to HR after saving
        emailService.sendStaffingRequestToHr(saved);

        return mapToResponse(saved);
    }

    @Override
    public List<StaffingRequestResponseDTO> getAll() {
        return repository.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Override
    public StaffingRequestResponseDTO getById(Long id) {
        StaffingRequest request = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Request not found with id: " + id));

        return mapToResponse(request);
    }

    @Override
    public StaffingRequestResponseDTO updateStatus(Long id, RequestStatus status) {
        StaffingRequest request = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Request not found with id: " + id));

        request.setStatus(status);
        StaffingRequest updated = repository.save(request);
        return mapToResponse(updated);
    }

    @Override
    public void delete(Long id) {
        if (!repository.existsById(id)) {
            throw new RuntimeException("Request not found with id: " + id);
        }
        repository.deleteById(id);
    }

    private StaffingRequestResponseDTO mapToResponse(StaffingRequest request) {
        return StaffingRequestResponseDTO.builder()
                .id(request.getId())
                .fullName(request.getFullName())
                .email(request.getEmail())
                .companyName(request.getCompanyName())
                .phoneNumber(request.getPhoneNumber())
                .staffingNeeds(request.getStaffingNeeds())
                .status(request.getStatus())
                .createdAt(request.getCreatedAt())
                .build();
    }
}
