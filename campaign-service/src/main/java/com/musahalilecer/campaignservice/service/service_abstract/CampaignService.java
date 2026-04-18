package com.musahalilecer.campaignservice.service.service_abstract;

import com.musahalilecer.campaignservice.dto.Request.CreateBankRequestDto;
import com.musahalilecer.campaignservice.dto.Request.CreateCampaignRequestDto;
import com.musahalilecer.campaignservice.dto.Request.UpdateBankRequestDto;
import com.musahalilecer.campaignservice.dto.Request.UpdateCampaignRequestDto;
import com.musahalilecer.campaignservice.dto.Response.CampaignDetailResponseDto;
import com.musahalilecer.campaignservice.dto.Response.CampaignResponseDto;
import com.musahalilecer.campaignservice.dto.Response.CampaignSummaryResponseDto;
import com.musahalilecer.campaignservice.model.entity.Campaign;

import java.util.List;

public interface CampaignService {

    CampaignSummaryResponseDto findCampaignSummaryById(Long id);
    CampaignDetailResponseDto findCampaignDetailById(Long id);
    CampaignSummaryResponseDto findByCampaignTitle(String campaignTitle);
    CampaignResponseDto findCampaignById(Long id);

    List<CampaignResponseDto> findByBank_BankName(String bankName);
    List<CampaignResponseDto> findByCampaignCategory(String category);

    Campaign createCampaign(CreateCampaignRequestDto createBankRequestDto);
    Campaign updateCampaign(Long id, UpdateCampaignRequestDto updateCampaignRequestDto);


    void deleteCampaign(Long id);


}
