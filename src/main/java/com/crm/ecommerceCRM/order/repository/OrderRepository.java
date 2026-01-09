package com.crm.ecommerceCRM.order.repository;

import com.crm.ecommerceCRM.order.entity.OrderEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface OrderRepository extends JpaRepository<OrderEntity, Long> {



}
