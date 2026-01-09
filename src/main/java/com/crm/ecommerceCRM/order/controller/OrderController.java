package com.crm.ecommerceCRM.order.controller;

import com.crm.ecommerceCRM.order.DTO.OrderRequestDTO;
import com.crm.ecommerceCRM.order.Enum.OrderStatus;
import com.crm.ecommerceCRM.order.entity.OrderEntity;
import com.crm.ecommerceCRM.order.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
public class OrderController {
    @Autowired
    private OrderService orderService;
    @PostMapping("/createOrder")
    public OrderEntity createOrder (@RequestBody OrderRequestDTO dto){
        return orderService.createOrder(dto);

    }
    @GetMapping("/getOrder/{orderId}")
    public OrderEntity getOrder(@PathVariable long orderId){
        return orderService.getOrder(orderId);
    }

    @PutMapping("/updateOrderStatus/{orderId}")
    public OrderEntity updateOrderStatus(@PathVariable long orderId, OrderStatus orderStatus){
       return orderService.updateOrderStatus(orderId, orderStatus);

    }

}
