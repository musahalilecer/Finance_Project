package com.musahalilecer.campaignservice.feign;

import com.musahalilecer.campaignservice.dto.Response.FinanceProductResponseDto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/campaign/feign")
public class FeignController {

    @Autowired
    private FeignCampaign feignCampaign;

    @GetMapping("/products")
    public ResponseEntity<List<FinanceProductResponseDto>> getAllFinanceProducts() {
        var products = feignCampaign.getAllFinanceProducts();
        return ResponseEntity.ok(products);
    }

    @GetMapping("/products/{id}")
    public ResponseEntity<FinanceProductResponseDto> getFinanceProductById(@PathVariable Long id) {
        var product = feignCampaign.getFinanceProductById(id);
        if (product == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(product);
    }

    @GetMapping("/products/bank/{id}")
    public ResponseEntity<List<FinanceProductResponseDto>> getProductsByBankId(@PathVariable Long id) {
        var products = feignCampaign.getProductsByBankId(id);
        if (products == null || products.isEmpty()) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(products);
    }
}
