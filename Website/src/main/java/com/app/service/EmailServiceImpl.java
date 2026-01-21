package com.app.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleM9999999999999999999999999999999ailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

import com.app.entity.StaffingRequest;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class EmailServiceImpl implements EmailService {

    private final JavaMailSender mailSender;

    @Value("${hr.email}")
    private String hrEmail;

    @Value("${spring.mail.username}")
    private String fromEmail;

    public void sendStaffingRequestToHr(StaffingRequest request) {

        String subject = "New Staffing Request Submitted";

        String body = "Hello HR,\n\n"
                + "A new staffing request has been submitted.\n\n"
                + "Full Name: " + request.getFullName() + "\n"
                + "Email: " + request.getEmail() + "\n"
                + "Company Name: " + request.getCompanyName() + "\n"
                + "Phone Number: " + request.getPhoneNumber() + "\n\n"
                + "Staffing Needs:\n" + request.getStaffingNeeds() + "\n\n"
                + "Regards,\nWebsite Contact Form";

        SimpleMailMessage message = new SimpleMailMessage();
        message.setFrom(fromEmail);
        message.setTo(hrEmail);
        message.setSubject(subject);
        message.setText(body);

        mailSender.send(message);
    }
}
