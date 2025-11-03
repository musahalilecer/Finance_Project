package com.musahalilecer.campaignservice.mapper;

import com.musahalilecer.campaignservice.dto.Request.BankRequestDto;
import com.musahalilecer.campaignservice.dto.Request.CreateBankRequestDto;
import com.musahalilecer.campaignservice.dto.Response.BankResponseDto;
import com.musahalilecer.campaignservice.dto.Response.BankSummaryResponseDto;
import com.musahalilecer.campaignservice.model.entity.Bank;

public class BankMapper {

    public static BankResponseDto toResponseDto(Bank bank) {
        BankResponseDto bankResponseDto = new BankResponseDto();
        bankResponseDto.setId(bank.getId());
        bankResponseDto.setBankName(bank.getBankName());
        bankResponseDto.setBankCode(bank.getBankCode());
        bankResponseDto.setBankLogo(bank.getBankLogo());
        bankResponseDto.setCampaigns(
                bank.getCampaigns().stream()
                        .map(campaign -> campaign.getBank().getBankName())
                        .toList()
        );
        return bankResponseDto;
    }

    public static BankSummaryResponseDto toSummaryDto(Bank bank){
        BankSummaryResponseDto bankSummaryResponseDto = new BankSummaryResponseDto();
        bankSummaryResponseDto.setId(bank.getId());
        bankSummaryResponseDto.setBankName(bank.getBankName());
        bankSummaryResponseDto.setBankCode(bank.getBankCode());
        bankSummaryResponseDto.setBankLogo(bank.getBankLogo());
        return bankSummaryResponseDto;
    }

    public static Bank toCreateEntity(CreateBankRequestDto createBankRequestDto) {
        Bank bank = new Bank();
        bank.setBankName(createBankRequestDto.getBankName());
        bank.setBankCode(createBankRequestDto.getBankCode());
        bank.setBankLogo(createBankRequestDto.getBankLogo());
        return bank;
    }

    public static Bank toEntity(BankRequestDto bankRequestDto) {
        Bank bank = new Bank();
        bank.setBankName(bankRequestDto.getBankName());
        bank.setBankCode(bankRequestDto.getBankCode());
        return bank;
    }
}
