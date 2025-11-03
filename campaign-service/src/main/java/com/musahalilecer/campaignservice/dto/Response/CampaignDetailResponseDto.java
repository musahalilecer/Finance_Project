package com.musahalilecer.campaignservice.dto.Response;

import java.util.Date;

public class CampaignDetailResponseDto {

    private Long id;
    private String campaignTitle;
    private String campaignDescription;
    private String campaignCategory;

    private String startDate;
    private String endDate;
    private Boolean isActive;

    private String bankName;

    public CampaignDetailResponseDto(Long id, String campaignTitle, String campaignDescription, String string, String bankName, Boolean active, Date startDate, Date endDate, String bankLogo) {
    }
}
