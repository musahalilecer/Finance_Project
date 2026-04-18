package com.musahalilecer.financeservice.mapper;

import com.musahalilecer.financeservice.dto.request.CreateBankRequest;
import com.musahalilecer.financeservice.dto.request.CreateFinanceRequest;
import com.musahalilecer.financeservice.dto.request.FinanceCalculationRequest;
import com.musahalilecer.financeservice.dto.request.UpdateFinanceProductRequest;
import com.musahalilecer.financeservice.dto.response.FinanceCalculationResponse;
import com.musahalilecer.financeservice.dto.response.FinanceProductDetailResponse;
import com.musahalilecer.financeservice.dto.response.FinanceProductResponse;
import com.musahalilecer.financeservice.model.FinanceProduct;

public class FinanceMapper {

    public static FinanceProductDetailResponse toFinanceProduct(FinanceProduct financeProduct) {
        var response = new FinanceProductDetailResponse();
        response.setId(financeProduct.getId());
        response.setName(financeProduct.getProductName());
        response.setType(financeProduct.getFinanceType().toString());
        response.setMonthlyProfitRate(financeProduct.getMonthlyProfitRate());
        response.setMinAmount(financeProduct.getMinAmount());
        response.setMaxAmount(financeProduct.getMaxAmount());
        response.setMinTermMonths(financeProduct.getMinTermMonths());
        response.setMaxTermMonths(financeProduct.getMaxTermMonths());
        return response;
    }

    public static FinanceProductResponse toFinanceProductResponse(FinanceProduct financeProduct) {
        var response = new FinanceProductResponse();
        response.setId(financeProduct.getId());
        response.setProductName(financeProduct.getProductName());
        response.setProductType(financeProduct.getFinanceType().toString());
        return response;
    }

    public static FinanceCalculationResponse toFinanceCalculation(FinanceProduct financeProduct, FinanceCalculationRequest req) {

        var response = new FinanceCalculationResponse();
        response.setId(financeProduct.getId());
        double amount = req.getAmount() != null ? req.getAmount() : 0.0;
        int term = req.getTermMonths() != null ? req.getTermMonths() : 0;
        Double monthlyRatePercent = req.getMonthlyProfitRate();

        if(monthlyRatePercent == null && financeProduct != null){
            monthlyRatePercent = financeProduct.getMonthlyProfitRate();
        }
        if(amount <=0 || term <=0){
            response.setMonthlyInstallment(0.0);
            response.setTotalProfit(0.0);
            response.setTotalRepayment(0.0);
            return response;
        }

        double monthlyInstallment;
        if(monthlyRatePercent == null || monthlyRatePercent == 0.0){
            monthlyInstallment = amount / term;
        }

        else {
            double monthlyRate = monthlyRatePercent / 100.0;
            monthlyInstallment = amount * monthlyRate / (1 - Math.pow(1 + monthlyRate, -term));
        }

        double totalRepayment = monthlyInstallment * term;
        double totalProfit = totalRepayment - amount;

        response.setMonthlyInstallment(round2(monthlyInstallment));
        response.setTotalRepayment(round2(totalRepayment));
        response.setTotalProfit(round2(totalProfit));

        return response;
    }


    public static FinanceProduct toCalculateFinance(FinanceCalculationRequest financeCalculationRequest){

        var financeProduct = new FinanceProduct();
        financeProduct.setId(financeCalculationRequest.getProductId());
        if(financeCalculationRequest.getMonthlyProfitRate() != null){
            financeProduct.setMonthlyProfitRate(financeCalculationRequest.getMonthlyProfitRate());
        }

        return financeProduct;

    }

    public static FinanceProduct createFinanceProduct(CreateFinanceRequest createFinanceRequest){
        var financeProduct = new FinanceProduct();
        financeProduct.setProductName(createFinanceRequest.getProductName());
        financeProduct.setFinanceType(createFinanceRequest.getFinanceType());
        financeProduct.setMonthlyProfitRate(createFinanceRequest.getMonthlyProfitRate());
        financeProduct.setMinTermMonths(createFinanceRequest.getMinTermMonths());
        financeProduct.setMaxTermMonths(createFinanceRequest.getMaxTermMonths());
        financeProduct.setMinAmount(createFinanceRequest.getMinAmount());
        financeProduct.setMaxAmount(createFinanceRequest.getMaxAmount());
        return financeProduct;
    }

    public static FinanceProduct updateFinanceProduct(Long id, UpdateFinanceProductRequest updateFinanceRequest){
        FinanceProduct financeProduct = new FinanceProduct();
        financeProduct.setProductName(updateFinanceRequest.getProductName());
        financeProduct.setFinanceType(updateFinanceRequest.getFinanceType());
        financeProduct.setMonthlyProfitRate(updateFinanceRequest.getMonthlyProfitRate());
        financeProduct.setMinTermMonths(updateFinanceRequest.getMinTermMonths());
        financeProduct.setMaxTermMonths(updateFinanceRequest.getMaxTermMonths());
        financeProduct.setMinAmount(updateFinanceRequest.getMinAmount());
        financeProduct.setMaxAmount(updateFinanceRequest.getMaxAmount());
        return financeProduct;
    }



    public static double round2(double value){
        return Math.round(value * 100.0) / 100.0;
    }

}
