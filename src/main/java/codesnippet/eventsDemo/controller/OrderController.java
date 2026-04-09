package codesnippet.eventsDemo.controller;

import codesnippet.eventsDemo.services.OrderService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/orders")
public class OrderController {

    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @PostMapping("/{orderId}")
    public String createOrder(@PathVariable  String orderId, @RequestParam double amount) {
        orderService.createOrder(orderId, amount);
        return "Order created with ID: " + orderId;
    }
}
