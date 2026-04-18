package com.musahalilecer.campaignservice.service.service_implementation;

import com.musahalilecer.campaignservice.dto.Request.CreateBankRequestDto;
import com.musahalilecer.campaignservice.dto.Request.UpdateBankRequestDto;
import com.musahalilecer.campaignservice.dto.Request.UpdateCampaignRequestDto;
import com.musahalilecer.campaignservice.dto.Response.BankResponseDto;
import com.musahalilecer.campaignservice.dto.Response.BankSummaryResponseDto;
import com.musahalilecer.campaignservice.mapper.BankMapper;
import com.musahalilecer.campaignservice.model.entity.Bank;
import com.musahalilecer.campaignservice.repository.BankRepository;
import com.musahalilecer.campaignservice.service.service_abstract.BankService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class BankServiceImp implements BankService {

    @Autowired
    private BankRepository bankRepository;

    public List<BankSummaryResponseDto> getAllBanks() {
        var banks = bankRepository.findAll();
        return banks.stream().map(BankMapper::toSummaryDto).toList();
    }

    @Override
    public BankResponseDto findByBankName(String bankName) {
        var bankByName = bankRepository.findByBankName(bankName);
        return BankMapper.toResponseDto(bankByName);
    }

    @Override
    public BankResponseDto findBankById(Long id) {
        var bankById = bankRepository.findBankById(id);
        return BankMapper.toResponseDto(bankById);
    }

    @Override
    public Optional<BankResponseDto> findByBankCode(String code) {
        // Optional<Bank> -> Optional<BankResponseDto>
        return bankRepository.findByBankCode(code)
                .map(BankMapper::toResponseDto);
    }

    @Override
    public BankSummaryResponseDto findBankSummaryById(Long id) {
        var bankSummaryById = bankRepository.findBankSummaryById(id);
        return BankMapper.toSummaryDto(bankSummaryById);
    }

    @Override
    public BankResponseDto findBankDetailById(Long id) {
        var bankDetailById = bankRepository.findBankDetailById(id);
        return BankMapper.toResponseDto(bankDetailById);
    }

    @Override
    public Bank createBank(CreateBankRequestDto createBankRequestDto) {
        var bank = BankMapper.toCreateEntity(createBankRequestDto);
        var savedBank = bankRepository.save(bank);
        return savedBank;
        /*
        Bank bank = new Bank();
        bank.setBankName(createBankRequestDto.getBankName());
        bank.setBankCode(createBankRequestDto.getBankCode());
        bank.setBankLogo(createBankRequestDto.getBankLogo());
        var savedBank = bankRepository.save(bank);
        return savedBank;

         */
    }

    @Override
    public Bank updateBank(Long id, UpdateBankRequestDto updateBankRequestDto) {
        Optional<Bank> optionalBank = bankRepository.findById(id);
        if (optionalBank.isPresent()) {
            Bank bankToUpdate = optionalBank.get();
            bankToUpdate.setBankName(updateBankRequestDto.getBankName());
            bankToUpdate.setBankCode(updateBankRequestDto.getBankCode());
            bankToUpdate.setBankLogo(updateBankRequestDto.getBankLogo());
            var updatedBank = bankRepository.save(bankToUpdate);
            return updatedBank;
        } else {
            throw new RuntimeException("Bank not found with id: " + id);
        }
    }

    @Override
    public void deleteBank(Long id) {
        bankRepository.deleteById(id);
    }

    @Override
    public BankResponseDto getBankByCampaigns(String campaignTitle) {
        var bankCampaign = bankRepository.getBankByCampaigns(campaignTitle);
        return BankMapper.toResponseDto(bankCampaign);
    }
}
