package codesnippet.eventsDemo.services;

import codesnippet.eventsDemo.events.OrderCreatedEvent;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;

@Service
public class OrderService {

    private final ApplicationEventPublisher eventPublisher;

    public OrderService(ApplicationEventPublisher eventPublisher) {
        this.eventPublisher = eventPublisher;
    }

    public void createOrder(String orderId, double amount) {
        // Simulate order creation logic
        System.out.println("Order created with ID: " + orderId);
        // Publish an event after creating the order
        eventPublisher.publishEvent(new OrderCreatedEvent(orderId, amount));
    }
}
