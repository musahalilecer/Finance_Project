package com.musahalilecer.financeservice.feign;

import com.musahalilecer.financeservice.dto.feigndto.BankDto;
import com.musahalilecer.financeservice.dto.feigndto.BankSummaryDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

@FeignClient(name = "campaign-service", path = "/banks")
public interface BankFeign {
    @GetMapping
    List<BankSummaryDto> getAllBanks();

    @GetMapping("/{id}")
    BankDto getBankById(@PathVariable("id") Long id);

    @GetMapping("/name/{bankName}")
    BankDto getBankByName(@PathVariable("bankName") String bankName);

    @GetMapping("/code/{code}")
    BankDto getBankByCode(@PathVariable("code") String code);
}
