package com.musahalilecer.financeservice.service;

import com.musahalilecer.financeservice.dto.request.CreateBankRequest;
import com.musahalilecer.financeservice.dto.request.CreateFinanceRequest;
import com.musahalilecer.financeservice.dto.request.UpdateFinanceProductRequest;
import com.musahalilecer.financeservice.dto.response.FinanceProductDetailResponse;
import com.musahalilecer.financeservice.dto.response.FinanceProductResponse;
import com.musahalilecer.financeservice.mapper.FinanceMapper;
import com.musahalilecer.financeservice.repository.BankRepository;
import com.musahalilecer.financeservice.repository.FinanceProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class FinanceProductService {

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

    public FinanceProductDetailResponse getFinanceProductById(Long id){
        var product = financeProductRepository.findById(id).orElseThrow(() -> new RuntimeException("Finance Product not found"));
        return FinanceMapper.toFinanceProduct(product);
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
}
