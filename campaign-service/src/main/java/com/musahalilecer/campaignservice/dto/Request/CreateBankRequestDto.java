package com.musahalilecer.campaignservice.dto.Request;

public class CreateBankRequestDto {

    private String bankName;
    private String bankCode;
    private String bankLogo;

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
    private void setBankLogo(String bankLogo) {
        this.bankLogo = bankLogo;
    }
}
