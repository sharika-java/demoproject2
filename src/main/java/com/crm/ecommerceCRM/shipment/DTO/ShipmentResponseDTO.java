package com.crm.ecommerceCRM.shipment.DTO;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
@Data
@AllArgsConstructor
@NoArgsConstructor
public class ShipmentResponseDTO {

    public String trackingNumber;
    public String shipmentStatus;
    public LocalDate shippedDate;
    public LocalDate deliveredDate;
}
