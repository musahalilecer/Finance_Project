package com.musahalilecer.financeservice.controller;

import com.musahalilecer.financeservice.dto.request.CreateFinanceRequest;
import com.musahalilecer.financeservice.dto.request.UpdateFinanceProductRequest;
import com.musahalilecer.financeservice.dto.response.BankResponseDto;
import com.musahalilecer.financeservice.dto.response.FinanceProductDetailResponse;
import com.musahalilecer.financeservice.dto.response.FinanceProductResponse;
import com.musahalilecer.financeservice.service.FinanceProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/finance/finance")
public class FinanceController {

    @Autowired
    private FinanceProductService financeService;

    @GetMapping("/finances")
    public ResponseEntity<List<FinanceProductResponse>> getAllFinanceProducts(){
        try{
            var list = financeService.getAllFinanceProducts();
            return ResponseEntity.ok(list);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @GetMapping("/financeDetail")
    public ResponseEntity<FinanceProductDetailResponse> getFinanceProductById(@PathVariable Long id){
        try{
            var product = financeService.getFinanceProductById(id);
            if(product.getBankId() != id){
                System.out.println("not matches id");
            }
            return ResponseEntity.ok(product);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @PostMapping("add_finance")
    public ResponseEntity<FinanceProductResponse> createFinanceProduct(@RequestBody CreateFinanceRequest financeRequest){
        try{
            var newProduct = financeService.createFinanceProduct(financeRequest);
            if(newProduct == null){
                System.out.println("Product is not created");
            }
            return ResponseEntity.ok(newProduct);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @PutMapping("/update_finance")
    public ResponseEntity<FinanceProductResponse> updatedFinanceProduct(@RequestBody UpdateFinanceProductRequest updateFinanceProductRequest, @PathVariable Long id){
        try{
            var updatedProduct = financeService.updateFinanceProduct(id, updateFinanceProductRequest);
            if(!(updatedProduct.getId().equals(id))){
                System.out.println("Product is not available");
            }
            return ResponseEntity.ok(updatedProduct);
        }
        catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @DeleteMapping
    public void deleteFinanceProduct(@PathVariable Long id){
        try{
            var deletedProduct = financeService.getFinanceProductById(id);
            if(!(deletedProduct.equals(id)))
                System.out.println("product is not found");
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        financeService.deleteFinanceProductById(id);
    }

    /*
    @Autowired
    private FinanceProductRepository financeProductRepository;
    @Autowired
    private BankRepository bankRepository;

    public List<FinanceProductResponse> getAllFinanceProducts(){
        var products = financeProductRepository.findAll();
        return products.stream()
                .map(FinanceMapper::toFinanceProductResponse)
                .collect(Collectors.toList());
    }

    public FinanceProductResponse getFinanceProductById(Long id){
        var product = financeProductRepository.findById(id).orElseThrow(() -> new RuntimeException("Finance Product not found"));
        return FinanceMapper.toFinanceProductResponse(product);
    }

    public Long getFinanceProductCount(){
        return financeProductRepository.count();
    }

    public void deleteFinanceProductById(Long id){
        var findProduct = financeProductRepository.findById(id).orElseThrow(() -> new RuntimeException("Finance Product not found"));
        if(findProduct == null){
            throw new RuntimeException("Finance Product not found");
        }
        financeProductRepository.deleteById(id);
    }

    public FinanceProductResponse createFinanceProduct(CreateFinanceRequest createFinanceRequest){
        var financeProduct = FinanceMapper.createFinanceProduct(createFinanceRequest);
        var findBank = bankRepository.findById(createFinanceRequest.getBankId()).orElseThrow(() -> new RuntimeException("Bank not found"));
        if(findBank == null){
            throw new RuntimeException("Bank not found");
        }
        var savedProduct = financeProductRepository.save(financeProduct);
        return FinanceMapper.toFinanceProductResponse(savedProduct);
    }

    public FinanceProductResponse updateFinanceProduct(Long id, UpdateFinanceProductRequest updateFinanceRequest){
        var findProduct = financeProductRepository.findById(id).orElseThrow(() -> new RuntimeException("Finance Product not found"));
        if(findProduct == null){
            throw new RuntimeException("Finance Product not found");
        }

        var findBank = bankRepository.findById(updateFinanceRequest.getBankId()).orElseThrow(() -> new RuntimeException("Bank not found"));
        if(findBank == null){
            throw new RuntimeException("Bank not found");
        }
        var updatedProduct = FinanceMapper.updateFinanceProduct(findProduct.getId(), updateFinanceRequest);
        updatedProduct.setProductName(updateFinanceRequest.getProductName());
        updatedProduct.setFinanceType(updateFinanceRequest.getFinanceType());
        updatedProduct.setMinAmount(updateFinanceRequest.getMinAmount());
        updatedProduct.setMaxAmount(updateFinanceRequest.getMaxAmount());
        updatedProduct.setMinTermMonths(updateFinanceRequest.getMinTermMonths());
        updatedProduct.setMaxTermMonths(updateFinanceRequest.getMaxTermMonths());
        updatedProduct.setMonthlyProfitRate(updateFinanceRequest.getMonthlyProfitRate());
        var savedProduct = financeProductRepository.save(updatedProduct);
        return FinanceMapper.toFinanceProductResponse(savedProduct);
    }
     */
}
