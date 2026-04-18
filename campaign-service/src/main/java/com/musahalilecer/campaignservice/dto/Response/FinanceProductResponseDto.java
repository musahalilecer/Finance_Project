package com.musahalilecer.campaignservice.dto.Response;

public class FinanceProductResponseDto {

    private Long id;
    private String productName;
    private String financeType;
    private Double monthlyProfitRate;
    private Integer minTermMonths;
    private Integer maxTermMonths;
    private Double minAmoutnt;
    private Double maxAmount;
    private Long bankId;




    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getBankId() {
        return bankId;
    }

    public void setBankId(Long bankId) {
        this.bankId = bankId;
    }

    public Double getMaxAmount() {
        return maxAmount;
    }

    public void setMaxAmount(Double maxAmount) {
        this.maxAmount = maxAmount;
    }

    public Integer getMaxTermMonths() {
        return maxTermMonths;
    }

    public void setMaxTermMonths(Integer maxTermMonths) {
        this.maxTermMonths = maxTermMonths;
    }

    public String getFinanceType() {
        return financeType;
    }

    public void setFinanceType(String financeType) {
        this.financeType = financeType;
    }


    public Double getMinAmoutnt() {
        return minAmoutnt;
    }

    public void setMinAmoutnt(Double minAmoutnt) {
        this.minAmoutnt = minAmoutnt;
    }

    public Double getMonthlyProfitRate() {
        return monthlyProfitRate;
    }

    public void setMonthlyProfitRate(Double monthlyProfitRate) {
        this.monthlyProfitRate = monthlyProfitRate;
    }

    public Integer getMinTermMonths() {
        return minTermMonths;
    }

    public void setMinTermMonths(Integer minTermMonths) {
        this.minTermMonths = minTermMonths;
    }
}
