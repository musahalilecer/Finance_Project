package com.musahalilecer.financeservice.model;

import jakarta.persistence.*;

import java.util.List;

@Entity
public class Bank {
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getBankName() {
        return bankName;
    }

    public void setBankName(String bankName) {
        this.bankName = bankName;
    }

    public String getLogoUrl() {
        return logoUrl;
    }

    public void setLogoUrl(String logoUrl) {
        this.logoUrl = logoUrl;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public List<FinanceProduct> getFinanceProducts() {
        return financeProducts;
    }

    public void setFinanceProducts(List<FinanceProduct> financeProducts) {
        this.financeProducts = financeProducts;
    }

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String bankName;
    private String logoUrl;
    private String description;

    @OneToMany(mappedBy = "bank", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<FinanceProduct> financeProducts;
}
