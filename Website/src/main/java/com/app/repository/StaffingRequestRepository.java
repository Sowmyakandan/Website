package com.app.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.app.entity.StaffingRequest;

public interface StaffingRequestRepository extends JpaRepository<StaffingRequest, Long> {

    boolean existsByEmailAndPhoneNumber(String email, String phoneNumber);
}
