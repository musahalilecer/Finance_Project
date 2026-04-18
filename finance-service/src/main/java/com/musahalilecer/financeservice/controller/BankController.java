package com.musahalilecer.financeservice.controller;

import com.musahalilecer.financeservice.dto.request.CreateBankRequest;
import com.musahalilecer.financeservice.dto.response.BankResponseDto;
import com.musahalilecer.financeservice.service.BankService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RequestMapping("/finance/bank")
@RestController
public class BankController {

    @Autowired
    private BankService bankService;

    @GetMapping("/banks")
    public ResponseEntity<List<BankResponseDto>> getAllBanks(){
        try{
            var list = bankService.getAllBanks();
            if(list.isEmpty())
                System.out.println("no Bank found");
            return ResponseEntity.ok(list);
        }
        catch (Exception e){
            return null;
        }
    }

    public ResponseEntity<BankResponseDto> findBankById(@PathVariable Long id){
        var findBank = bankService.getBankById(id);
        if(findBank == null){
            return null;
        }
        return ResponseEntity.ok(findBank);
    }

    public ResponseEntity<BankResponseDto> createBank(CreateBankRequest createBankRequest){
        try{
            var createdBank = bankService.createBank(createBankRequest);
            return ResponseEntity.ok(createdBank);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public ResponseEntity<Void> deleteBank(@PathVariable Long id){
        try{
            bankService.deleteBank(id);
            return ResponseEntity.ok().build();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
