// java
package com.musahalilecer.campaignservice.controller;

import com.musahalilecer.campaignservice.dto.Request.CreateBankRequestDto;
import com.musahalilecer.campaignservice.dto.Request.UpdateBankRequestDto;
import com.musahalilecer.campaignservice.dto.Response.BankResponseDto;
import com.musahalilecer.campaignservice.dto.Response.BankSummaryResponseDto;
import com.musahalilecer.campaignservice.service.service_implementation.BankServiceImp;
import jakarta.ws.rs.BadRequestException;
import jakarta.ws.rs.NotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/banks")
public class BankController {

    @Autowired
    private BankServiceImp bankService;

    @GetMapping
    public ResponseEntity<List<BankSummaryResponseDto>> getAllBanks() {
        List<BankSummaryResponseDto> banks = bankService.getAllBanks();
        return ResponseEntity.ok(banks);
    }

    @GetMapping("/{id}")
    public ResponseEntity<BankResponseDto> getBankById(@PathVariable Long id) {
        BankResponseDto bank = bankService.findBankById(id);
        return ResponseEntity.ok(bank);
    }

    @GetMapping("/name/{bankName}")
    public ResponseEntity<BankResponseDto> getBankByName(@PathVariable String bankName){
        try{
            BankResponseDto bank = bankService.findByBankName(bankName);
            if (bank == null || !bankName.equals(bank.getBankName())) {
                throw new NotFoundException("Bank not found with name: " + bankName);
            }
            return ResponseEntity.ok(bank);
        } catch (NotFoundException e){
            e.printStackTrace();
            return ResponseEntity.notFound().build();
        } catch (Exception e){
            e.printStackTrace();
            return ResponseEntity.badRequest().build();
        }
    }

    @GetMapping("/code/{code}")
    public ResponseEntity<BankResponseDto> getBankByCode(@PathVariable String code){
        try{
            Optional<BankResponseDto> bankOpt = bankService.findByBankCode(code);
            if (bankOpt.isEmpty()){
                throw new NotFoundException("Bank not found with code: " + code);
            }
            return ResponseEntity.ok(bankOpt.get());
        } catch (NotFoundException e){
            e.printStackTrace();
            return ResponseEntity.notFound().build();
        } catch (Exception e){
            e.printStackTrace();
            return ResponseEntity.badRequest().build();
        }
    }

    // Aynı path (/banks) ile çakışmayı önlemek için params ile ayrıştırma yapıldı:
    // GET /banks?campaignTitle=...
    @GetMapping(params = "campaignTitle")
    public ResponseEntity<BankResponseDto> getBankByCampaigns(@RequestParam("campaignTitle") String campaignTitle){
        try{
            BankResponseDto bank = bankService.getBankByCampaigns(campaignTitle);
            return ResponseEntity.ok(bank);
        } catch (NotFoundException e){
            e.printStackTrace();
            return ResponseEntity.notFound().build();
        } catch (BadRequestException e){
            e.printStackTrace();
            return ResponseEntity.badRequest().build();
        } catch (Exception e){
            e.printStackTrace();
            return ResponseEntity.internalServerError().build();
        }
    }

    @GetMapping("/summary/{id}")
    public ResponseEntity<BankSummaryResponseDto> findBankSummaryById(@PathVariable Long id){
        try{
            var summaryBank = bankService.findBankSummaryById(id);
            var findBank = bankService.findBankById(id);
            if(summaryBank == null){
                throw new NotFoundException("Bank summary not found with id: " + id);
            } else if(!summaryBank.getId().equals(findBank.getId())){
                throw new NotFoundException("Bank id mismatch for summary with id: " + id);
            }
            return ResponseEntity.ok(summaryBank);
        } catch (Exception e){
            return ResponseEntity.badRequest().build();
        }
    }

    @GetMapping("/detail/{id}")
    public ResponseEntity<BankResponseDto> findBankDetailById(@PathVariable Long id){
        try{
            var bankDetail = bankService.findBankDetailById(id);
            var findBank = bankService.findBankById(id);
            if(bankDetail == null){
                throw new NotFoundException("Bank detail not found with id: " + id);
            } else if(!bankDetail.getId().equals(findBank.getId())){
                throw new NotFoundException("Bank id mismatch for detail with id: " + id);
            }
            return ResponseEntity.ok(bankDetail);
        } catch (Exception e){
            return ResponseEntity.badRequest().build();
        }
    }

    @PostMapping
    public ResponseEntity<BankResponseDto> createBank(@RequestBody CreateBankRequestDto createBankRequestDto){
        try{
            var createdBank = bankService.createBank(createBankRequestDto);
            var responseDto = bankService.findBankById(createdBank.getId());
            return ResponseEntity.ok(responseDto);
        } catch (Exception e){
            return ResponseEntity.badRequest().build();
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<BankResponseDto> updateBank(@PathVariable Long id, @RequestBody UpdateBankRequestDto updateBankRequestDto){
        try{
            var updatedBank = bankService.updateBank(id, updateBankRequestDto);
            var responseDto = bankService.findBankById(updatedBank.getId());
            return ResponseEntity.ok(responseDto);
        } catch (Exception e){
            return ResponseEntity.badRequest().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteBank(@PathVariable Long id){
        try{
            bankService.deleteBank(id);
            return ResponseEntity.ok().build();
        } catch (Exception e){
            return ResponseEntity.badRequest().build();
        }
    }
}