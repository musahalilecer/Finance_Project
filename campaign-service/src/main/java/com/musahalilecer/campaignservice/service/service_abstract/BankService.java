package com.musahalilecer.campaignservice.service.service_abstract;

import com.musahalilecer.campaignservice.dto.Request.CreateBankRequestDto;
import com.musahalilecer.campaignservice.dto.Request.UpdateBankRequestDto;
import com.musahalilecer.campaignservice.dto.Request.UpdateCampaignRequestDto;
import com.musahalilecer.campaignservice.dto.Response.BankResponseDto;
import com.musahalilecer.campaignservice.dto.Response.BankSummaryResponseDto;
import com.musahalilecer.campaignservice.model.entity.Bank;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Optional;

public interface BankService {

  //  List<BankSummaryResponseDto> getAllBanks();
    BankResponseDto findByBankName(String bankName);
    BankResponseDto findBankById(Long id);
    Optional<BankResponseDto> findByBankCode(String code);

    BankSummaryResponseDto findBankSummaryById(Long id);
    BankResponseDto findBankDetailById(Long id);
    BankResponseDto getBankByCampaigns(String campaignTitle);

    Bank createBank(CreateBankRequestDto createBankRequestDto);
    Bank updateBank(Long id, UpdateBankRequestDto updateBankRequestDto);

    void deleteBank(Long id);

}
