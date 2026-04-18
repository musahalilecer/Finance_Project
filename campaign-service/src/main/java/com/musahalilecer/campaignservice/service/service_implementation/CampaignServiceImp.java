package com.musahalilecer.campaignservice.service.service_implementation;

import com.musahalilecer.campaignservice.dto.Request.CreateCampaignRequestDto;
import com.musahalilecer.campaignservice.dto.Request.UpdateBankRequestDto;
import com.musahalilecer.campaignservice.dto.Request.UpdateCampaignRequestDto;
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

    public List<CampaignResponseDto> getAllCampaigns(){
        var campaigns = campaignRepository.findAll();
        return campaigns.stream().map(CampaignMapper::campaignResponseDto).toList();
    }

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
    public List<CampaignResponseDto> findByBank_BankName(String bankName) {
        var findCampaignByBank = campaignRepository.findByBank_BankName(bankName);
        return findCampaignByBank.stream().map(CampaignMapper::campaignResponseDto).toList();
    }

    @Override
    public List<CampaignResponseDto> findByCampaignCategory(String category) {
        // String -> enum dönüşümü yapılır, repository enum ile arar
        var campaignCategory = CampaignMapper.toCategory(category);
        var campaigns = campaignRepository.findByCampaignCategory(campaignCategory);

        // ConcurrentModification riski olmadan sadece aktif olanları filtrele
        return campaigns.stream()
                .filter(c -> Boolean.TRUE.equals(c.getActive()))
                .map(CampaignMapper::campaignResponseDto)
                .toList();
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
    public Campaign updateCampaign(Long id, UpdateCampaignRequestDto updateBankRequestDto) {
        var findCampaignForUpdating = campaignRepository.findCampaignById(id);
        findCampaignForUpdating.setCampaignTitle(updateBankRequestDto.getCampaignTitle());
        findCampaignForUpdating.setCampaignDescription(updateBankRequestDto.getCampaignDescription());
        findCampaignForUpdating.setCampaignCategory(
                CampaignMapper.toCategory(updateBankRequestDto.getCampaignCategory())
        );
        findCampaignForUpdating.setActive(updateBankRequestDto.getActive());
        findCampaignForUpdating.setStartDate(updateBankRequestDto.getStartDate());
        findCampaignForUpdating.setEndDate(updateBankRequestDto.getEndDate());
        var updatedCampaign = campaignRepository.save(findCampaignForUpdating);
        return updatedCampaign;
    }

    @Override
    public void deleteCampaign(Long id) {
        campaignRepository.deleteById(id);
    }
}
