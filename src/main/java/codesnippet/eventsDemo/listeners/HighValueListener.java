package codesnippet.eventsDemo.listeners;

import codesnippet.eventsDemo.events.OrderCreatedEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

@Component
public class HighValueListener {

    @EventListener(condition = "#event.amount > 1000") // Only handle events where the amount is greater than 1000
    public void handleHighValueOrder(OrderCreatedEvent event) {
        System.out.println("High value order detected! Order ID: " + event.getOrderId() + ", Amount: " + event.getAmount());
        throw new RuntimeException("Exception in HighValueListener for order ID: " + event.getOrderId());
    }
}
