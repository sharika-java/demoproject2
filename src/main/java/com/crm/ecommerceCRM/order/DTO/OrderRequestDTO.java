package com.crm.ecommerceCRM.order.DTO;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
@Data
@AllArgsConstructor
@NoArgsConstructor
public class OrderRequestDTO {

    private long customerId;
    private double amount;
    private LocalDate orderedDate;
    private LocalDate deliveredDate;
}
