package com.app.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.app.dto.StaffingRequestCreateDTO;
import com.app.dto.StaffingRequestResponseDTO;
import com.app.entity.StaffingRequest.RequestStatus;
import com.app.service.StaffingRequestService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/staffing-requests")
@RequiredArgsConstructor
public class StaffingRequestController {

    private final StaffingRequestService service;

    // ✅ 1) Submit Contact Form
    @PostMapping("/contactForm")
    public ResponseEntity<StaffingRequestResponseDTO> create(@Valid @RequestBody StaffingRequestCreateDTO dto) {
        return ResponseEntity.ok(service.create(dto));
    }

    // ✅ 2) Get All Requests (Admin)
    @GetMapping("/allRequests")
    public ResponseEntity<List<StaffingRequestResponseDTO>> getAll() {
        return ResponseEntity.ok(service.getAll());
    }

    // ✅ 3) Get Request By Id (Admin)
    @GetMapping("/{id}")
    public ResponseEntity<StaffingRequestResponseDTO> getById(@PathVariable Long id) {
        return ResponseEntity.ok(service.getById(id));
    }

    // ✅ 4) Update Status (Admin)
    @PatchMapping("/{id}/status")
    public ResponseEntity<StaffingRequestResponseDTO> updateStatus(
            @PathVariable Long id,
            @RequestParam RequestStatus status
    ) {
        return ResponseEntity.ok(service.updateStatus(id, status));
    }

    // ✅ 5) Delete Request (Admin)
    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.ok("Deleted Successfully");
    }
}
