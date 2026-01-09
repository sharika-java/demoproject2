package com.crm.ecommerceCRM.shipment.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class ShipmentEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long shipmentId;
    private long orderId;
    private String shipmentStatus;
    @Column(unique = true)
    private String trackingNumber;
    private LocalDate shippedDate;
    private LocalDate deliveredDate;


}
