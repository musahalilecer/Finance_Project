package com.musahalilecer.campaignservice.dto.Response;

import java.util.List;

public class BankResponseDto {

    private Long id;
    private String bankName;
    private String bankCode;
    private String bankLogo;
    private List<String> campaigns;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getBankLogo() {
        return bankLogo;
    }

    public void setBankLogo(String bankLogo) {
        this.bankLogo = bankLogo;
    }

    public String getBankCode() {
        return bankCode;
    }

    public void setBankCode(String bankCode) {
        this.bankCode = bankCode;
    }

    public String getBankName() {
        return bankName;
    }

    public void setBankName(String bankName) {
        this.bankName = bankName;
    }
    public List<String> getCampaigns(){
        return campaigns;
    }

    public void setCampaigns(List<String> campaigns){
        this.campaigns = campaigns;
    }

}
