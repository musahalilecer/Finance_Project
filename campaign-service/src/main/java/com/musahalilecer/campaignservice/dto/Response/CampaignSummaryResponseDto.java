package com.musahalilecer.campaignservice.dto.Response;

public class CampaignSummaryResponseDto {

    private Long id;
    private String CampaignTitle;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCampaignTitle() {
        return CampaignTitle;
    }

    public void setCampaignTitle(String campaignTitle) {
        CampaignTitle = campaignTitle;
    }

    public CampaignSummaryResponseDto(Long id, String campaignTitle){
        this.id = id;
        this.CampaignTitle = campaignTitle;
    }

}
