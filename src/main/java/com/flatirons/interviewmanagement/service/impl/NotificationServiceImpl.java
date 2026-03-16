package com.flatirons.interviewmanagement.service.impl;

import com.flatirons.interviewmanagement.service.NotificationService;
import org.springframework.stereotype.Service;

@Service
public class NotificationServiceImpl implements NotificationService {

    @Override
    public void sendNotification(String email) {

        System.out.println("Notification sent to " + email);
    }
}