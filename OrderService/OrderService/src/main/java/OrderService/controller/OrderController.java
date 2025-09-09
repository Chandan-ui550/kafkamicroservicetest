package OrderService.controller;

import OrderService.kafka.OrderProducer;
import com.chandan.BaseDomain.entity.Order;
import com.chandan.BaseDomain.entity.OrderEvent;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;

@RestController()
@RequestMapping("/api/v1")
public class OrderController {

    private OrderProducer orderProducer;

    public OrderController(OrderProducer orderProducer) {
        this.orderProducer = orderProducer;
    }

    @PostMapping("/order")
    String  placeOrder(@RequestBody Order order){

        order.setOrderId(UUID.randomUUID().toString());

        OrderEvent orderEvent = new OrderEvent();
        orderEvent.setStatus("PLACED");
        orderEvent.setMessage("Order Placed Successfully in Order Service");
        orderEvent.setOrder(order); // Use the correct setter for the order object

        orderProducer.sendMessage(orderEvent);
         return "Order Placed Successfully";
    }
}