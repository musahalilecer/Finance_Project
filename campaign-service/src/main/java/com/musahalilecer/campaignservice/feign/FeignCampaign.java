package com.musahalilecer.campaignservice.feign;

import com.musahalilecer.campaignservice.dto.Response.CampaignResponseDto;
import com.musahalilecer.campaignservice.dto.Response.FinanceProductResponseDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

@FeignClient(name = "finance-service", path = "/finance/banks")
public interface FeignCampaign {
    @GetMapping
    List<FinanceProductResponseDto> getAllFinanceProducts();

    @GetMapping("/{id}")
    FinanceProductResponseDto getFinanceProductById(@PathVariable("id") Long id);

    @GetMapping("/finances/by-bank/{id}")
    List<FinanceProductResponseDto> getProductsByBankId(@PathVariable("id") Long id);

}
