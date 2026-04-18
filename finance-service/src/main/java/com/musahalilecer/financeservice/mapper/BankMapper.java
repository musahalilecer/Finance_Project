package com.musahalilecer.financeservice.mapper;

import com.musahalilecer.financeservice.dto.request.CreateBankRequest;
import com.musahalilecer.financeservice.dto.request.UpdateBankRequest;
import com.musahalilecer.financeservice.dto.response.BankResponseDto;
import com.musahalilecer.financeservice.model.Bank;

public class BankMapper {

    public static BankResponseDto bankResponseDto(Bank bank){
        BankResponseDto bankResponseDto = new BankResponseDto();
        bankResponseDto.setId(bank.getId());
        bankResponseDto.setName(bankResponseDto.getName());
        bankResponseDto.setDescription(bankResponseDto.getDescription());
        bankResponseDto.setLogoUrl(bankResponseDto.getLogoUrl());
        return bankResponseDto;
    }

    public static Bank createBankDto(CreateBankRequest createBankRequest){
        Bank bank = new Bank();
        bank.setBankName(createBankRequest.getBankName());
        bank.setDescription(createBankRequest.getDescription());
        bank.setLogoUrl(createBankRequest.getLogoUrl());
        return bank;
    }

    public static Bank updateBankDto(UpdateBankRequest updateBankRequest){
        Bank bank = new Bank();
        bank.setBankName(updateBankRequest.getBankName());
        bank.setLogoUrl(updateBankRequest.getLogoUrl());
        bank.setDescription(updateBankRequest.getDescription());
        return bank;
    }
}
