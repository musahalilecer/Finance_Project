package com.musahalilecer.financeservice.feign;

import com.musahalilecer.financeservice.dto.feigndto.BankDto;
import com.musahalilecer.financeservice.dto.feigndto.BankSummaryDto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/finance/banks")
public class BankFeignController {

    @Autowired
    private BankFeign bankFeign;

    @GetMapping
    public List<BankSummaryDto> getAllBanks(){
        return bankFeign.getAllBanks();
    }

    @GetMapping("/{id}")
    public BankDto getBankById(@PathVariable("id") Long id){
        return bankFeign.getBankById(id);
    }

    @GetMapping("/name/{bankName}")
    public BankDto getBankByName(@PathVariable("bankName") String bankName){
        return bankFeign.getBankByName(bankName);
    }

    @GetMapping("/code/{code}")
    public BankDto getBankByCode(@PathVariable("code") String code){
        return bankFeign.getBankByCode(code);
    }
}
