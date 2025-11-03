package com.musahalilecer.campaignservice.dto.Request;

public class CampaignRequestDto {

    private String campaignTitle;
    private String description;
    private String campaignCategory;

    public String getCampaignTitle() {
        return campaignTitle;
    }
    public void setCampaignName(String campaignTitle) {
        this.campaignTitle = campaignTitle;
    }
    public String getDescription() {
        return description;
    }
    public void setDesctription(String description){
        this.description = description;
    }
    public String getCampaignCategory(){
        return campaignCategory;
    }
    public void setCampaignCategory(String campaignCategory){
        this.campaignCategory = campaignCategory;
    }

}
