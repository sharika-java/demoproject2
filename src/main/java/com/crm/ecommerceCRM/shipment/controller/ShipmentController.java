package com.crm.ecommerceCRM.shipment.controller;

import com.crm.ecommerceCRM.shipment.DTO.ShipmentRequestDTO;
import com.crm.ecommerceCRM.shipment.DTO.ShipmentResponseDTO;
import com.crm.ecommerceCRM.shipment.Enum.DeliveryStatus;
import com.crm.ecommerceCRM.shipment.entity.ShipmentEntity;
import com.crm.ecommerceCRM.shipment.service.ShipmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class ShipmentController {

    @Autowired
    private ShipmentService shipmentService;
    @PostMapping("/createShipment")
    public ResponseEntity<ShipmentEntity> createShipment (@RequestBody ShipmentRequestDTO dto){
       ShipmentEntity shipment = shipmentService.createShipment(dto);
       return ResponseEntity.status(HttpStatus.CREATED).body(shipment);
    }
    @GetMapping("/getShipment/{trackingNumber}")
    public ShipmentResponseDTO getShipment(@PathVariable String trackingNumber ){

        return shipmentService.shipmentDetails( trackingNumber);
    }

    @GetMapping("/getAllShipments")
    public List<ShipmentEntity> allShipments(){
        return shipmentService.getAllShipment();
    }

    @PutMapping("/updateStatus/{orderId}")
    public ResponseEntity<ShipmentEntity>updateDeliveryStatus(@PathVariable long orderID, @RequestParam DeliveryStatus status){
        return ResponseEntity.ok(shipmentService.updateDeliveryStatus(orderID, status));
    }

}
