package com.musahalilecer.campaignservice.repository;

import com.musahalilecer.campaignservice.dto.Request.CreateCampaignRequestDto;
import com.musahalilecer.campaignservice.dto.Response.CampaignDetailResponseDto;
import com.musahalilecer.campaignservice.dto.Response.CampaignResponseDto;
import com.musahalilecer.campaignservice.dto.Response.CampaignSummaryResponseDto;
import com.musahalilecer.campaignservice.model.entity.Campaign;
import com.musahalilecer.campaignservice.model.enumeration.CampaignCategory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CampaignRepository extends JpaRepository<Campaign, Long> {

    Campaign findCampaignSummaryById(Long id);
    Campaign findCampaignDetailById(Long id);
    Campaign findByCampaignTitle(String campaignTitle);
    Campaign findCampaignById(Long id);

    List<Campaign> findByBank_BankName(String bankName);
    List<Campaign> findByCampaignCategory(CampaignCategory campaignCategory);
}
