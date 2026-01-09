package com.crm.ecommerceCRM.shipment.repository;

import com.crm.ecommerceCRM.shipment.entity.ShipmentEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
@Repository
public interface ShipmentRepository extends JpaRepository<ShipmentEntity, Long> {

    Optional<ShipmentEntity> findByTrackingNumber (String trackingNumber);
    Optional<ShipmentEntity> findByOrderId(Long orderId);
}
