package com.payment.service.model;

import java.math.BigDecimal;
import java.util.UUID;

import com.payment.service.dto.AccountRequestDTO;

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
    private BigDecimal taxCredit;
    private BigDecimal taxDebit;

    public Account(AccountRequestDTO accountRequestDTO) {
        this.id = UUID.randomUUID();
        this.tradingName = accountRequestDTO.getTradingName();
        this.ownerName = accountRequestDTO.getOwnerName();
        this.ispb = accountRequestDTO.getIspb();
        this.taxCredit = accountRequestDTO.getTaxCredit();
        this.taxDebit = accountRequestDTO.getTaxDebit();
    }
}
