package com.example.crud_form.service.interfac;

import com.example.crud_form.entity.Site;

import java.util.List;

public interface SiteService {

    // Create
    Site save(Site site);

    // Read All
    List<Site> getAllSites();

    // Read By Id
    Site getSiteById(Long id);

    // Update
    Site updateSite(Long id, Site site);

    // Delete
    void deleteSiteById(Long id);
}