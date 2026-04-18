package com.musahalilecer.financeservice.dto.request;

import com.musahalilecer.financeservice.model.Bank;
import com.musahalilecer.financeservice.model.enums.FinanceType;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

public class CreateFinanceRequest {

    public FinanceType getFinanceType() {
        return financeType;
    }

    public void setFinanceType(FinanceType financeType) {
        this.financeType = financeType;
    }

    public Double getMonthlyProfitRate() {
        return monthlyProfitRate;
    }

    public void setMonthlyProfitRate(Double monthlyProfitRate) {
        this.monthlyProfitRate = monthlyProfitRate;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public Integer getMinTermMonths() {
        return minTermMonths;
    }

    public void setMinTermMonths(Integer minTermMonths) {
        this.minTermMonths = minTermMonths;
    }

    public Double getMinAmount() {
        return minAmount;
    }

    public void setMinAmount(Double minAmount) {
        this.minAmount = minAmount;
    }

    public Integer getMaxTermMonths() {
        return maxTermMonths;
    }

    public void setMaxTermMonths(Integer maxTermMonths) {
        this.maxTermMonths = maxTermMonths;
    }

    public Double getMaxAmount() {
        return maxAmount;
    }

    public void setMaxAmount(Double maxAmount) {
        this.maxAmount = maxAmount;
    }

    private FinanceType financeType;
    private String productName;
    private Double monthlyProfitRate;
    private Integer minTermMonths;
    private Integer maxTermMonths;
    private Double minAmount;
    private Double maxAmount;

    public Long getBankId() {
        return bankId;
    }

    public void setBankId(Long bankId) {
        this.bankId = bankId;
    }

    private Long bankId;


}
