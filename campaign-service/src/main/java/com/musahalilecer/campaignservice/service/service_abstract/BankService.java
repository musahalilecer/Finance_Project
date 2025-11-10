package com.musahalilecer.campaignservice.service.service_abstract;

import com.musahalilecer.campaignservice.dto.Request.CreateBankRequestDto;
import com.musahalilecer.campaignservice.dto.Request.UpdateBankRequestDto;
import com.musahalilecer.campaignservice.dto.Request.UpdateCampaignRequestDto;
import com.musahalilecer.campaignservice.dto.Response.BankResponseDto;
import com.musahalilecer.campaignservice.dto.Response.BankSummaryResponseDto;
import com.musahalilecer.campaignservice.model.entity.Bank;
import org.springframework.data.jpa.repository.Query;

public interface BankService {
    BankResponseDto findByBankName(String bankName);
    BankResponseDto findBankById(Long id);
    BankResponseDto findBankByCode(String code);

    BankSummaryResponseDto findBankSummaryById(Long id);
    BankResponseDto findBankDetailById(Long id);

    Bank createBank(CreateBankRequestDto createBankRequestDto);
    Bank updateBank(Long id, UpdateBankRequestDto updateBankRequestDto);

    void deleteBank(Long id);

    BankResponseDto getBankByCampaigns(String campaignTitle);
}
