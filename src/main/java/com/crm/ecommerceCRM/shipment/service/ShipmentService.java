package com.crm.ecommerceCRM.shipment.service;

import com.crm.ecommerceCRM.shipment.DTO.ShipmentRequestDTO;
import com.crm.ecommerceCRM.shipment.DTO.ShipmentResponseDTO;
import com.crm.ecommerceCRM.shipment.Enum.DeliveryStatus;
import com.crm.ecommerceCRM.shipment.entity.ShipmentEntity;
import com.crm.ecommerceCRM.shipment.repository.ShipmentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

@Service
public class ShipmentService {

    @Autowired
    private ShipmentRepository shipmentRepo;

    public ShipmentEntity createShipment (ShipmentRequestDTO shipmentDto){

        ShipmentEntity shipment = new ShipmentEntity();
        shipment.setOrderId(shipmentDto.orderId);
        shipment.setShipmentStatus(DeliveryStatus.CREATED.name());
        shipment.setShippedDate(LocalDate.now());
        shipment.setTrackingNumber(generateTrackingNumber());
       return shipmentRepo.save(shipment);


    }

    public String generateTrackingNumber(){
        return "TRK" + UUID.randomUUID().toString().substring(0,8).toUpperCase();
    }

    public ShipmentResponseDTO shipmentDetails(String trackingNumber){
        ShipmentEntity shipment  =  shipmentRepo.findByTrackingNumber(trackingNumber).orElseThrow(()-> new RuntimeException("Tracking number not found"));

       ShipmentResponseDTO dto = new ShipmentResponseDTO();

      dto.setTrackingNumber(shipment.getTrackingNumber());
       dto.setShipmentStatus(shipment.getShipmentStatus());
        dto.setShippedDate(shipment.getShippedDate());
        dto.setShippedDate(shipment.getDeliveredDate());
        return dto;


    }

    public List<ShipmentEntity> getAllShipment(){
       return  shipmentRepo.findAll();
    }

    public ShipmentEntity updateDeliveryStatus (Long orderId, DeliveryStatus status){
        ShipmentEntity shipment = shipmentRepo.findByOrderId(orderId).orElseThrow(()-> new RuntimeException("Shipment details not found"));
        shipment.setShipmentStatus(status.name());
        if(status == DeliveryStatus.DELIVERED){
            shipment.setDeliveredDate(LocalDate.now());
        }
        return shipmentRepo.save(shipment);
    }


}
