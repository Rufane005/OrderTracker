package com.example.ordertracker.controller;

import com.example.ordertracker.entity.OrderStatus;
import com.example.ordertracker.repository.WebhookLogRepository;
import com.example.ordertracker.service.OrderService;
import com.example.ordertracker.entity.WebhookLog;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@RequestMapping("/api/webhooks")
public class WebhookController {

    private final OrderService orderService;
    private final WebhookLogRepository webhookLogRepository;

    public WebhookController(OrderService orderService, WebhookLogRepository webhookLogRepository) {
        this.orderService = orderService;
        this.webhookLogRepository = webhookLogRepository;
    }

    @PostMapping("/payment")
    public ResponseEntity<String> handlePaymentWebhook(@RequestBody Map<String, Object> payload) {
        saveLog("PAYMENT_UPDATE", payload.toString());
        return ResponseEntity.ok("Payment processed");
    }

    @PostMapping("/shipment")
    public ResponseEntity<String> handleShipmentWebhook(@RequestBody Map<String, Object> payload) {
        saveLog("SHIPMENT_UPDATE", payload.toString());

        String orderNumber = (String) payload.get("order_number");
        String statusString = (String) payload.get("status");
        OrderStatus status = OrderStatus.valueOf(statusString.toUpperCase());

        orderService.updateOrderStatus(orderNumber, status);

        return ResponseEntity.ok("Shipment processed");
    }
    private void saveLog(String type, String content) {
        WebhookLog log = new WebhookLog();
        log.setEventType(type);
        log.setPayload(content);
        log.setStatus("PROCESSED");
        webhookLogRepository.save(log);
    }
}