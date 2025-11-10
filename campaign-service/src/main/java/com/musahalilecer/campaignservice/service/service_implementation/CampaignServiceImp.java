package com.musahalilecer.campaignservice.service.service_implementation;

import com.musahalilecer.campaignservice.dto.Request.CreateBankRequestDto;
import com.musahalilecer.campaignservice.dto.Request.CreateCampaignRequestDto;
import com.musahalilecer.campaignservice.dto.Response.CampaignDetailResponseDto;
import com.musahalilecer.campaignservice.dto.Response.CampaignResponseDto;
import com.musahalilecer.campaignservice.dto.Response.CampaignSummaryResponseDto;
import com.musahalilecer.campaignservice.mapper.CampaignMapper;
import com.musahalilecer.campaignservice.model.entity.Campaign;
import com.musahalilecer.campaignservice.repository.BankRepository;
import com.musahalilecer.campaignservice.repository.CampaignRepository;
import com.musahalilecer.campaignservice.service.service_abstract.CampaignService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CampaignServiceImp implements CampaignService {

    @Autowired
    private CampaignRepository campaignRepository;

    @Autowired
    private BankRepository bankRepository;

    @Override
    public CampaignSummaryResponseDto findCampaignSummaryById(Long id) {
        Campaign campaignSummaryById = campaignRepository.findCampaignSummaryById(id);
        return CampaignMapper.toSummaryDto(campaignSummaryById);
    }

    @Override
    public CampaignDetailResponseDto findCampaignDetailById(Long id) {
        var campaignDetailById = campaignRepository.findCampaignDetailById(id);
        return CampaignMapper.toDetailResponseDto(campaignDetailById);
    }

    @Override
    public CampaignSummaryResponseDto findByCampaignTitle(String campaignTitle) {
        var campaignByTitle = campaignRepository.findByCampaignTitle(campaignTitle);
        return CampaignMapper.toSummaryDto(campaignByTitle);
    }

    @Override
    public CampaignResponseDto findCampaignById(Long id) {
        var campaignById = campaignRepository.findCampaignById(id);
        return CampaignMapper.campaignResponseDto(campaignById);
    }

    @Override
    public List<CampaignResponseDto> findCampaignByBank(String bankName) {
        var findCampaignByBank = campaignRepository.findCampaignByBank(bankName);
        return findCampaignByBank.stream().map(CampaignMapper::campaignResponseDto).toList();
    }

    @Override
    public List<CampaignResponseDto> findCampaignByCategory(String category) {
        var findCampaignByCategory = campaignRepository.findCampaignByCategory(category);
        for(Campaign campaign : findCampaignByCategory){
            if(campaign.getActive().booleanValue() == Boolean.FALSE){
                findCampaignByCategory.remove(campaign);
            }
        }
        return findCampaignByCategory.stream().map(CampaignMapper::campaignResponseDto).toList();
    }

    @Override
    public Campaign createCampaign(CreateCampaignRequestDto createCampaignRequestDto) {

        /*
                Author author = AuthorMapper.toEntity(authorDto);
        Author savedAuthor = authorRepository.save(author);
        return AuthorMapper.toDTo(savedAuthor);
         */

        Campaign campaign = new Campaign();
        campaign.setCampaignTitle(createCampaignRequestDto.getCampaignTitle());
        campaign.setCampaignCategory(CampaignMapper.toCategory(createCampaignRequestDto.getCampaignCategory()));
        campaign.setCampaignDescription(createCampaignRequestDto.getCampaingDescription());
        var savedCampaign = campaignRepository.save(campaign);
        return savedCampaign;
    }


    @Override
    public Campaign updateCampaign(Long id, CreateBankRequestDto createBankRequestDto) {
        var findCampaignForUpdating = campaignRepository.findCampaignById(id);
        var updatedCampaign = campaignRepository.save(findCampaignForUpdating);
        return updatedCampaign;
    }

    @Override
    public void deleteCampaign(Long id) {
        campaignRepository.deleteById(id);
    }
}
