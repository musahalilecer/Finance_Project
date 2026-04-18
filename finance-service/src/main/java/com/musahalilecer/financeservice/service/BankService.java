package com.musahalilecer.financeservice.service;

import com.musahalilecer.financeservice.dto.request.CreateBankRequest;
import com.musahalilecer.financeservice.dto.request.UpdateBankRequest;
import com.musahalilecer.financeservice.dto.response.BankResponseDto;
import com.musahalilecer.financeservice.mapper.BankMapper;
import com.musahalilecer.financeservice.repository.BankRepository;
import com.musahalilecer.financeservice.repository.FinanceProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class BankService {
    @Autowired
    private BankRepository bankRepository;

    @Autowired
    private FinanceProductRepository financeProductRepository;

    public List<BankResponseDto> getAllBanks(){
        var list = bankRepository.findAll();
        return list.stream().map(BankMapper::bankResponseDto).collect(Collectors.toList());
    }

    public BankResponseDto getBankById(Long id){
        var bank = bankRepository.findById(id).orElseThrow(()-> new RuntimeException("Bank not found"));
        return BankMapper.bankResponseDto(bank);
    }

    public BankResponseDto createBank(CreateBankRequest createBankRequest){
        var bank = BankMapper.createBankDto(createBankRequest);
        var savedBank = bankRepository.save(bank);
        return BankMapper.bankResponseDto(savedBank);
        /*
        var bank = BankMapper.createBankDto(createBankRequest);
        bank.setBankName(createBankRequest.getBankName());
        bank.setDescription(createBankRequest.getDescription());
        bank.setLogoUrl(createBankRequest.getLogoUrl());
        // Fİnance Products eklenecek
        var savedBank = bankRepository.save(bank);
        return BankMapper.bankResponseDto(savedBank);

         */
    }

    public BankResponseDto updateBank(Long id, UpdateBankRequest updateBankRequest){
        var bank = bankRepository.findById(id).orElseThrow(()-> new RuntimeException("Bank not found"));
        bank.setBankName(updateBankRequest.getBankName());
        bank.setDescription(updateBankRequest.getDescription());
        bank.setLogoUrl(updateBankRequest.getLogoUrl());
        // Finance Products güncellenecek
        var updatedBank = bankRepository.save(bank);
        return BankMapper.bankResponseDto(updatedBank);
    }

    public void deleteBank(Long id){
        var bank = bankRepository.findById(id).orElseThrow(()-> new RuntimeException("Bank not found"));
        bankRepository.delete(bank);
    }
}
