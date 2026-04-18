package com.musahalilecer.campaignservice.controller;

import com.musahalilecer.campaignservice.dto.Request.CreateCampaignRequestDto;
import com.musahalilecer.campaignservice.dto.Request.UpdateCampaignRequestDto;
import com.musahalilecer.campaignservice.dto.Response.CampaignResponseDto;
import com.musahalilecer.campaignservice.dto.Response.CampaignSummaryResponseDto;
import com.musahalilecer.campaignservice.model.entity.Campaign;
import com.musahalilecer.campaignservice.service.service_implementation.CampaignServiceImp;
import jakarta.ws.rs.NotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/campaigns")
public class CampaignController {

    @Autowired
    private CampaignServiceImp campaignService;

    @GetMapping
    public ResponseEntity<List<CampaignResponseDto>> getCampaigns(){
        try{
            List<CampaignResponseDto> campaignResponseDto = campaignService.getAllCampaigns();
            return ResponseEntity.ok(campaignResponseDto);
        }
        catch (NotFoundException exception){
            throw new NotFoundException("Campaigns not found");
        }
        catch (Exception e){
            return ResponseEntity.badRequest().build();
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<CampaignResponseDto> getCampaignById(Long id){
        try{
            CampaignResponseDto campaignResponseDto = campaignService.findCampaignById(id);
            return ResponseEntity.ok(campaignResponseDto);
        }
        catch (NotFoundException exception){
            throw new NotFoundException("Campaign not found with id: " + id);
        }
        catch (Exception e){
            return ResponseEntity.badRequest().build();
        }
    }

    @GetMapping("/bank/{bankName}")
    public ResponseEntity<List<CampaignResponseDto>> getCampaignsByBankName(String bankName){
        try{
            List<CampaignResponseDto> campaignResponseDto = campaignService.findByBank_BankName(bankName);
            return ResponseEntity.ok(campaignResponseDto);
        }
        catch (NotFoundException exception){
            throw new NotFoundException("Campaigns not found for bank: " + bankName);
        }
        catch (Exception e){
            return ResponseEntity.badRequest().build();
        }
    }
/*
    @GetMapping("/category/{category}")
    public ResponseEntity<List<CampaignResponseDto>> getCampaignsByCategory(String category){
        try{
            List<CampaignResponseDto> campaignResponseDto = campaignService.findByCampaignCategory(category);
            return ResponseEntity.ok(campaignResponseDto);
        }
        catch (NotFoundException exception){
            throw new NotFoundException("Campaigns not found for category: " + category);
        }
        catch (Exception e){
            return ResponseEntity.badRequest().build();
        }
    }

 */

    @GetMapping("/summary/{id}")
    public ResponseEntity<CampaignSummaryResponseDto> getCampaignSummarieById(Long id){
        try{
            CampaignSummaryResponseDto campaignSummary = campaignService.findCampaignSummaryById(id);
            return ResponseEntity.ok(campaignSummary);
        }
        catch (NotFoundException exception){
            throw new NotFoundException("Campaign summaries not found");
        }
        catch (Exception e){
            return ResponseEntity.badRequest().build();
        }
    }
    @GetMapping("/{campaignTitle}")
    public ResponseEntity<List<CampaignSummaryResponseDto>> getCampaignByTitle(String campaignTitle){
        try{
            CampaignSummaryResponseDto campaignSummary = campaignService.findByCampaignTitle(campaignTitle);
            return ResponseEntity.ok(List.of(campaignSummary));
        }
        catch (NotFoundException exception){
            throw new NotFoundException("Campaign not found with title: " + campaignTitle);
        }
        catch (Exception e){
            return ResponseEntity.badRequest().build();
        }
    }
    /*
    @GetMapping("/bank/{bankName}")
    public ResponseEntity<List<CampaignResponseDto>> findCampaignByBank(String bankName){
        try{
            List<CampaignResponseDto> getCampaignsByBank = campaignService.findByBank_BankName(bankName);
            return ResponseEntity.ok(getCampaignsByBank);
        }
        catch (NotFoundException exception){
            throw new NotFoundException("Campaigns not found for bank: " + bankName);
        }
        catch (Exception e){
            return ResponseEntity.badRequest().build();
        }
    }

     */

    @GetMapping("/category/{category}")
    public ResponseEntity<List<CampaignResponseDto>> getCampaignsByCategory(@PathVariable String category){
        try{
            List<CampaignResponseDto> campaignResponseDto = campaignService.findByCampaignCategory(category);
            return ResponseEntity.ok(campaignResponseDto);
        }
        catch (NotFoundException exception){
            throw new NotFoundException("Campaigns not found for category: " + category);
        }
        catch (Exception e){
            return ResponseEntity.badRequest().build();
        }
    }

    @PostMapping
    public ResponseEntity<Campaign> createCampaign(@RequestBody CreateCampaignRequestDto campaignResponseDto){
        try{
            var createdCampaign = campaignService.createCampaign(campaignResponseDto);
            return ResponseEntity.ok(createdCampaign);
        }
        catch (Exception e){
            return ResponseEntity.badRequest().build();
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<Campaign> updateCampaign(@PathVariable Long id, @RequestBody UpdateCampaignRequestDto campaignRequestDto) throws Exception {
        try{
            var updatedCampaign = campaignService.updateCampaign(id, campaignRequestDto);
            return ResponseEntity.ok(updatedCampaign);
        }
        catch (NotFoundException exception){
            throw new NotFoundException("Campaign not found with id: " + id);
        }
        catch (Exception e){
            throw new Exception("An error occurred while updating the campaign with id: " + id);
        }
    }

    @DeleteMapping("/{id}")
    public void deleteCampaign(@PathVariable Long id) throws Exception {
        try{
            campaignService.deleteCampaign(id);
        }
        catch (NotFoundException exception){
            throw new NotFoundException("Campaign not found with id: " + id);
        }
        catch (Exception e){
            throw new Exception("An error occurred while deleting the campaign with id: " + id);
        }
    }
    /*
        CampaignSummaryResponseDto findCampaignSummaryById(Long id);
    CampaignDetailResponseDto findCampaignDetailById(Long id);
    CampaignSummaryResponseDto findByCampaignTitle(String campaignTitle);
    CampaignResponseDto findCampaignById(Long id);

    List<CampaignResponseDto> findCampaignByBank(String bankName);
    List<CampaignResponseDto> findCampaignByCategory(String category);

    Campaign createCampaign(CreateCampaignRequestDto createBankRequestDto);
    Campaign updateCampaign(Long id, CreateBankRequestDto createBankRequestDto);
    void deleteCampaign(Long id);
     */
}
