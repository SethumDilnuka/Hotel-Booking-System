package org.example.HotelBooking;

import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import org.example.HotelBooking.dto.NotificationDTO;
import org.example.HotelBooking.notification.NotificationService;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableAsync;

@SpringBootApplication
@EnableAsync
@RequiredArgsConstructor

public class HotelBookingApplication {

    private final NotificationService notificationService;

    public static void main(String[] args) {
        SpringApplication.run(HotelBookingApplication.class, args);
    }


    @PostConstruct
    public void sendDummyEmail() {
        NotificationDTO notificationDTO = NotificationDTO.builder()
                .recipient("sethumdilnukadesilva@gmail.com")
                .subject("Test email")
                .body("Test email body")
                .build();

        notificationService.sendEmail(notificationDTO);
    }
}