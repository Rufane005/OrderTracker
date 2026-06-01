package com.example.ordertracker.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Entity
@Table(name = "webhook_log")
@Data
public class WebhookLog {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(columnDefinition = "TEXT")
    private String payload;

    private String eventType;
    private String status;
    private LocalDateTime receivedAt;

    public WebhookLog() {
        this.receivedAt = LocalDateTime.now();
    }
}