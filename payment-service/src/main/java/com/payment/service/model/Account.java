package com.payment.service.model;

import java.math.BigDecimal;
import java.util.UUID;

import jakarta.persistence.Entity;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@NoArgsConstructor
@AllArgsConstructor
@Getter 
@Setter
public class Account {
    private UUID id;
    private String tradingName;
    private String ownerName;
    private String ispb;
    private BigDecimal tax;
}
