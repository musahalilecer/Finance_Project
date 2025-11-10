package com.musahalilecer.campaignservice.dto.Request;

import java.util.List;

public class UpdateBankRequestDto {

    private String bankName;
    private String bankCode;
    private String bankLogo;
    private List<Long> campaignIds;

    public List<Long> getCampaignIds() {
        return campaignIds;
    }
    public void setCampaignIds(List<Long> campaignIds) {
        this.campaignIds = campaignIds;
    }

    public String getBankName() {
        return bankName;
    }

    public void setBankName(String bankName) {
        this.bankName = bankName;
    }

    public String getBankCode() {
        return bankCode;
    }

    public void setBankCode(String bankCode) {
        this.bankCode = bankCode;
    }

    public String getBankLogo() {
        return bankLogo;
    }

    public void setBankLogo(String bankLogo) {
        this.bankLogo = bankLogo;
    }
}
