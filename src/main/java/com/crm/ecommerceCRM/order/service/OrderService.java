package com.crm.ecommerceCRM.order.service;

import com.crm.ecommerceCRM.order.DTO.OrderRequestDTO;
import com.crm.ecommerceCRM.order.Enum.OrderStatus;
import com.crm.ecommerceCRM.order.entity.OrderEntity;
import com.crm.ecommerceCRM.order.repository.OrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;

@Service
public class OrderService {
    @Autowired
    private OrderRepository orderRepo;

    public OrderEntity createOrder(OrderRequestDTO dto){
        OrderEntity order = new OrderEntity();
        order.setCustomerId(dto.getCustomerId());
        order.setAmount(dto.getAmount());
        order.setOrderStatus(OrderStatus.PLACED.name());
        order.setOrderedDate(LocalDate.now());

       return  orderRepo.save(order);
    }

    public OrderEntity getOrder (Long orderId){
       OrderEntity order = orderRepo.findById(orderId).orElseThrow(()-> new RuntimeException("Order details not found"));
               return order;

    }

    public OrderEntity updateOrderStatus (long orderId, OrderStatus status) {
        OrderEntity newOrder = orderRepo.findById(orderId).orElseThrow(() -> new RuntimeException("Order details not found"));
        newOrder.setOrderStatus(status.name());
        if(status == OrderStatus.DELIVERED){
            newOrder.setDeliveredDate(LocalDate.now());
        }
        return orderRepo.save(newOrder);
    }
}
