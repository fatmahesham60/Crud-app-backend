package com.example.crud_form.service.impl;

import com.example.crud_form.entity.CountrySequence;
import com.example.crud_form.entity.Site;
import com.example.crud_form.repository.CountrySequenceRepository;
import com.example.crud_form.repository.SiteRepository;
import com.example.crud_form.service.interfac.SiteService;
import com.example.crud_form.util.CountryCodeResolver;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class SiteServiceImpl implements SiteService {

    private final SiteRepository siteRepository;
    private final CountrySequenceRepository sequenceRepository;

    public SiteServiceImpl(SiteRepository siteRepository,
                           CountrySequenceRepository sequenceRepository) {
        this.siteRepository = siteRepository;
        this.sequenceRepository = sequenceRepository;
    }

    @Override
    @Transactional
    public Site save(Site site) {
        String countryCode = CountryCodeResolver.resolve(site.getCountry());

        CountrySequence seq = sequenceRepository.findByCountryCodeForUpdate(countryCode)
                .orElseGet(() -> new CountrySequence(countryCode, 0));

        int nextNumber = seq.getLastNumber() + 1;
        seq.setLastNumber(nextNumber);
        sequenceRepository.save(seq);

        site.setSiteCode(String.format("%s-%03d", countryCode, nextNumber));

        return siteRepository.save(site);
    }

    @Override
    public List<Site> getAllSites() {
        return siteRepository.findAll();
    }

    @Override
    public Site getSiteById(Long id) {
        return siteRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Site not found with id: " + id));
    }

    @Override
    @Transactional
    public Site updateSite(Long id, Site site) {
        Site existingSite = getSiteById(id);

        existingSite.setSiteName(site.getSiteName());
        existingSite.setDescription(site.getDescription());
        existingSite.setCountry(site.getCountry());

        return siteRepository.save(existingSite);
    }

    @Override
    @Transactional
    public void deleteSiteById(Long id) {
        if (!siteRepository.existsById(id)) {
            throw new RuntimeException("Site not found with id: " + id);
        }
        siteRepository.deleteById(id);
    }
}
