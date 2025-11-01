package com.musahalilecer.campaignservice.model.entity;

import jakarta.persistence.*;

import java.util.List;

@Entity
@Table(name = "banks")
public class Bank {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "bank_name")
    private String bankName;
    @Column(name = "bank_code")
    private String bankCode;
    @Column(name = "bank_logo")
    private String bankLogo;

    @OneToMany(mappedBy = "bank", cascade = CascadeType.ALL, fetch = FetchType.LAZY)    @JoinColumn(name = "bank_id")
    @Column(name = "campaigns")
    private List<Campaign> campaigns;

}
