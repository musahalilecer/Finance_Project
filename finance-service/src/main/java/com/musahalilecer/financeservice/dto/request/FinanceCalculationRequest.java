package com.musahalilecer.financeservice.dto.request;

public class FinanceCalculationRequest {
    public Long getBankId() {
        return bankId;
    }

    public void setBankId(Long bankId) {
        this.bankId = bankId;
    }

    public Long getProductId() {
        return productId;
    }

    public void setProductId(Long productId) {
        this.productId = productId;
    }

    public Double getAmount() {
        return amount;
    }

    public void setAmount(Double amount) {
        this.amount = amount;
    }

    public Integer getTermMonths() {
        return termMonths;
    }

    public void setTermMonths(Integer termMonths) {
        this.termMonths = termMonths;
    }

    public Double getMonthlyProfitRate() {
        return monthlyProfitRate;
    }

    public void setMonthlyProfitRate(Double monthlyProfitRate) {
        this.monthlyProfitRate = monthlyProfitRate;
    }

    private Long bankId;              // opsiyonel: belirli bankanın ürünü seçilecekse
    private Long productId;           // belirli bir ürüne göre hesaplama
    private Double amount;            // finansman tutarı
    private Integer termMonths;       // vade
    private Double monthlyProfitRate;
}
