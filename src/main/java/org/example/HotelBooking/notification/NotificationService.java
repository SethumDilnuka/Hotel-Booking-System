package org.example.HotelBooking.notification;

import org.example.HotelBooking.dto.NotificationDTO;

public interface NotificationService {

    void sendEmail(NotificationDTO notificationDTO);

    void sendSms();
    void sendWhatsApp();
}
