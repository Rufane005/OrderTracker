package com.example.ordertracker.service;

import com.example.ordertracker.entity.Order;
import com.example.ordertracker.entity.OrderStatus;
import com.example.ordertracker.repository.OrderRepository;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class OrderService {
    private final OrderRepository orderRepository;
    private final JavaMailSender mailSender;

    public OrderService(OrderRepository orderRepository, JavaMailSender mailSender) {
        this.orderRepository = orderRepository;
        this.mailSender = mailSender;
    }

    @Transactional
    public void updateOrderStatus(String orderNumber, OrderStatus newStatus) {
        Order order = orderRepository.findByOrderNumber(orderNumber)
                .orElseThrow(() -> new RuntimeException("Sifariş tapılmadı"));

        order.setStatus(newStatus);
        orderRepository.save(order);

        if (newStatus == OrderStatus.PAID) {
            sendEmail(order.getCustomerEmail(), "Sifarişiniz ödənildi!", "Sifarişiniz uğurla tamamlandı.");
        }
    }

    private void sendEmail(String to, String subject, String text) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setTo(to);
        message.setSubject(subject);
        message.setText(text);
        mailSender.send(message);
    }
}