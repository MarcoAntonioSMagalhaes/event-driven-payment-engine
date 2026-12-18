package com.payment.service.dto;

import java.math.BigDecimal;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class AccountRequestDTO {
    private String tradingName;
    private String ownerName;
    private String ispb;
    private BigDecimal taxCredit;
    private BigDecimal taxDebit;
}
