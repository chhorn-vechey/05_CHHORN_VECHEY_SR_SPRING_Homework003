package org.hw.hw.service;

import org.hw.hw.model.entity.VenueModel;
import org.hw.hw.model.request.VenueRequest;

import java.util.List;

public interface VenueService {
    VenueModel findById(Long id);
    List<VenueModel> findAll(int page, int size);
    VenueModel create(VenueRequest request);
    VenueModel update(Long id, VenueRequest request);
    void delete(Long id);
}