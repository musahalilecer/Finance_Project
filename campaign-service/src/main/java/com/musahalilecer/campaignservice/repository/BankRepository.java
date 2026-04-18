package com.musahalilecer.campaignservice.repository;

import com.musahalilecer.campaignservice.dto.Response.BankResponseDto;
import com.musahalilecer.campaignservice.model.entity.Bank;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface BankRepository extends JpaRepository<Bank, Long> {

    Bank findByBankName(String bankName);
    Bank findBankById(Long id);
    Optional<Bank> findByBankCode(String bankCode);

    Bank findBankSummaryById(Long id);
    Bank findBankDetailById(Long id);

    @Query("SELECT b FROM Bank  b JOIN b.campaigns c WHERE c.campaignTitle = :campaignTitle")
    Bank getBankByCampaigns(String campaignTitle);
}
