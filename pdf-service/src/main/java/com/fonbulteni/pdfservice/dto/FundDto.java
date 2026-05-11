package com.fonbulteni.pdfservice.dto;

import lombok.Data;

@Data
public class FundDto {
    private Long id;
    private String name;
    private String category;
    private String riskLevel;
    private Double returnRate;
    private Double fundSize;
    private String period;
    private Boolean isFutureTrade;
    private String createdAt;
}