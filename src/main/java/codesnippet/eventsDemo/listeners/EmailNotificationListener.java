package codesnippet.eventsDemo.listeners;

import codesnippet.eventsDemo.events.OrderCreatedEvent;
import org.springframework.context.event.EventListener;
import org.springframework.core.annotation.Order;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;

@Component

public class EmailNotificationListener {

    @EventListener
//    @Order(2) // Set the order of execution (lower value means higher priority)
    @Async
    public void handleOrderCreatedEvent(OrderCreatedEvent event) throws InterruptedException {
        // Simulate sending an email notification
        System.out.println("Email notification sent for order ID: " + event.getOrderId());
        Thread.sleep(3000);
        System.out.println("Email notification process completed for order ID: " + event.getOrderId());

    }

}
