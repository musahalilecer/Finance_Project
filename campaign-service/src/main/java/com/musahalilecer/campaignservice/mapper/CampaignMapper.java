package com.musahalilecer.campaignservice.mapper;

import com.musahalilecer.campaignservice.dto.Request.CampaignRequestDto;
import com.musahalilecer.campaignservice.dto.Request.CreateCampaignRequestDto;
import com.musahalilecer.campaignservice.dto.Request.UpdateCampaignRequestDto;
import com.musahalilecer.campaignservice.dto.Response.CampaignDetailResponseDto;
import com.musahalilecer.campaignservice.dto.Response.CampaignResponseDto;
import com.musahalilecer.campaignservice.dto.Response.CampaignSummaryResponseDto;
import com.musahalilecer.campaignservice.exception.NotConvertEnumToString;
import com.musahalilecer.campaignservice.exception.NotFoundEnum;
import com.musahalilecer.campaignservice.model.entity.Campaign;
import com.musahalilecer.campaignservice.model.enumeration.CampaignCategory;

import java.util.Locale;

public class CampaignMapper {

    public static CampaignCategory toCategory(String value){
        try{
            return CampaignCategory.valueOf(value.trim().toUpperCase(Locale.ROOT));
        }
        catch (NotConvertEnumToString e){
            throw new NotConvertEnumToString("Cannot convert String to CampaignCategory Enum: " + e.getMessage());
        }
        catch (NotFoundEnum e){
            throw new NotFoundEnum("CampaignCategory Enum not found for value: " + value);
        }

    }
    public static CampaignResponseDto campaignResponseDto(Campaign campaign){
        /*
            private Long id;
    private String campaignTitle;
    private String campaignDescription;
    private String campaignCategory;

    private String bankName;
         */
        CampaignResponseDto campaignResponseDto = new CampaignResponseDto();
        campaignResponseDto.setId(campaign.getId());
        campaignResponseDto.setCampaignTitle(campaign.getCampaignTitle());
        campaignResponseDto.setCampaignDescription(campaign.getCampaignDescription());
        campaignResponseDto.setCampaignCategory(campaign.getCampaignCategory().toString());
        campaignResponseDto.setBankName(campaign.getBank().getBankName());
        return campaignResponseDto;
    }

    public static CampaignDetailResponseDto toDetailResponseDto(Campaign campaign){
        CampaignDetailResponseDto campaignDetailResponseDto = new CampaignDetailResponseDto(
                campaign.getId(),
                campaign.getCampaignTitle(),
                campaign.getCampaignDescription(),
                campaign.getCampaignCategory().toString(),
                campaign.getBank().getBankName(),
                campaign.getActive(),
                campaign.getStartDate(),
                campaign.getEndDate(),
                campaign.getBank().getBankLogo()
        );
        return campaignDetailResponseDto;
    }

    public static CampaignSummaryResponseDto toSummaryDto(Campaign campaign){
        CampaignSummaryResponseDto campaignSummaryResponseDto = new CampaignSummaryResponseDto();
        campaignSummaryResponseDto.setId(campaign.getId());
        campaignSummaryResponseDto.setCampaignTitle(campaign.getCampaignTitle());
        return campaignSummaryResponseDto;
    }

    public static Campaign toEntity(CampaignRequestDto campaignRequestDto){
        Campaign campaign = new Campaign();
        campaign.setCampaignTitle(campaignRequestDto.getCampaignTitle());
        campaign.setCampaignDescription(campaignRequestDto.getDescription());
        campaign.setCampaignCategory(toCategory(campaignRequestDto.getCampaignCategory().toString()));
        return campaign;
    }

    public static Campaign toCreateEntity(CreateCampaignRequestDto campaignRequestDto){
        Campaign campaign = new Campaign();
        campaign.setCampaignTitle(campaignRequestDto.getCampaignTitle());
        campaign.setCampaignDescription(campaignRequestDto.getCampaingDescription());
        campaign.setCampaignCategory(toCategory(campaignRequestDto.getCampaignCategory().toString()));
        return campaign;
    }

    public static Campaign toUpdateEntity(UpdateCampaignRequestDto campaignRequestDto){
        Campaign campaign = new Campaign();
        campaign.setCampaignTitle(campaignRequestDto.getCampaignTitle());
        campaign.setCampaignDescription(campaignRequestDto.getCampaignDescription());
        campaign.setCampaignCategory(toCategory(campaignRequestDto.getCampaignCategory()));
        campaign.setActive(campaignRequestDto.getActive());
        campaign.setStartDate(campaignRequestDto.getStartDate());
        campaign.setEndDate(campaignRequestDto.getEndDate());
        return campaign;
    }
}
