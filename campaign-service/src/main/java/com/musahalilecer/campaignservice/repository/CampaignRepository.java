package com.musahalilecer.campaignservice.repository;

import com.musahalilecer.campaignservice.model.entity.Campaign;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CampaignRepository extends JpaRepository<Campaign, Long> {

    Campaign findCampaignByTitle(String title);
    Campaign findCampaignById(Long id);

    Campaign findCampaignByBank(String bankName);
    List<Campaign> findCampaignByCategory(String category);

}
