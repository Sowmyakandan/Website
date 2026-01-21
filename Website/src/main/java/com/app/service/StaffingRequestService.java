package com.app.service;

import java.util.List;

import com.app.dto.StaffingRequestCreateDTO;
import com.app.dto.StaffingRequestResponseDTO;
import com.app.entity.StaffingRequest.RequestStatus;

public interface StaffingRequestService {

    StaffingRequestResponseDTO create(StaffingRequestCreateDTO dto);

    List<StaffingRequestResponseDTO> getAll();

    StaffingRequestResponseDTO getById(Long id);

    StaffingRequestResponseDTO updateStatus(Long id, RequestStatus status);

    void delete(Long id);
}
