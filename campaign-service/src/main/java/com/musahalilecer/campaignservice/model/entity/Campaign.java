package com.musahalilecer.campaignservice.model.entity;

import com.musahalilecer.campaignservice.model.enumeration.CampaignCategory;
import jakarta.persistence.*;

import java.util.Date;

@Entity
@Table(name = "campaigns")
public class Campaign {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "campaign_name")
    private String campaignName;
    @Column(name = "campaign_description")
    private String campaignDescription;
    @Column(name = "campaign_category")
    @Enumerated(EnumType.STRING)
    private CampaignCategory campaignCategory;

    private Date startDate;
    private Date endDate;
    private Boolean isActive;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "bank_id")
    private Bank bank;
}
