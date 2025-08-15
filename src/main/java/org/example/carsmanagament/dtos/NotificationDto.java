package org.example.carsmanagament.dtos;

import lombok.Data;

import java.time.LocalDateTime;
import java.util.Map;

@Data
public class NotificationDto {


    private String channel;
    private String template;
    private Map<String, Object> payload;
    private String status;
    private LocalDateTime scheduledAt;
    private LocalDateTime sentAt;
}
