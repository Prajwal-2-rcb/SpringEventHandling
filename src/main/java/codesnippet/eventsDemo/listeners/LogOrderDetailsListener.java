package codesnippet.eventsDemo.listeners;

import codesnippet.eventsDemo.events.OrderCreatedEvent;
import org.springframework.context.event.EventListener;
import org.springframework.core.annotation.Order;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;

@Component

public class LogOrderDetailsListener {

    @EventListener
//    @Order(1) // Set the order of execution (lower value means higher priority)
    @Async
    public void logOrderDetails(OrderCreatedEvent event) throws InterruptedException {
        // Simulate logging order details
        System.out.println("Logging details for order ID: " + event.getOrderId());
        Thread.sleep(1000);
        System.out.println("Order details logged for order ID: " + event.getOrderId());
    }

}
