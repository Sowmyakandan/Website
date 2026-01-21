package com.app.dto;

import java.time.LocalDateTime;

import com.app.entity.StaffingRequest.RequestStatus;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class StaffingRequestResponseDTO {
    private Long id;
    private String fullName;
    private String email;
    private String companyName;
    private String phoneNumber;
    private String staffingNeeds;
    private RequestStatus status;
    private LocalDateTime createdAt;
}
