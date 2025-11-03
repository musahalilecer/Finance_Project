package com.musahalilecer.campaignservice.dto.Request;

import java.util.Date;

public class CreateCampaignRequestDto {

    private String campaignName;
    private String campaingDescription;
    private String campaignCategory;

    public String getCampaignName(){
        return campaignName;
    }

    public void setCampaignName(String campaignName){
        this.campaignName = campaignName;
    }

    public String getCampaingDescription(){
        return campaingDescription;
    }

    public void setCampaingDescription(String campaingDescription){
        this.campaingDescription = campaingDescription;
    }

    public String getCampaignCategory(){
        return campaignCategory;
    }
    public void setCampaignCategory(String campaignCategory){
        this.campaignCategory = campaignCategory;
    }

/*
    private Date startDate;
    private Date endDate;
    private Boolean isActive;

    public Date getStartDate() {
        return startDate;
    }

    public void setStartDate(Date startDate) {
        this.startDate = startDate;
    }

    public Boolean getActive() {
        return isActive;
    }

    public void setActive(Boolean active) {
        isActive = active;
    }

    public Date getEndDate() {
        return endDate;
    }

    public void setEndDate(Date endDate) {
        this.endDate = endDate;
    }
     */
}
