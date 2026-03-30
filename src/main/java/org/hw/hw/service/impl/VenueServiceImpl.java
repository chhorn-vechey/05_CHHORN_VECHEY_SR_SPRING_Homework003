package org.hw.hw.service.impl;

import lombok.RequiredArgsConstructor;
import org.hw.hw.exception.ResourceNotFoundException;
import org.hw.hw.model.entity.VenueModel;
import org.hw.hw.model.request.VenueRequest;
import org.hw.hw.repository.VenueRepository;
import org.hw.hw.service.VenueService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class VenueServiceImpl implements VenueService {

    private final VenueRepository venueRepository;

    @Override
    public VenueModel findById(Long id) {
        return venueRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Venue not found with id: " + id));
    }

    @Override
    public List<VenueModel> findAll(int page, int size) {
        int offset = (page - 1) * size;
        return venueRepository.findAllPaged(offset, size);
    }

    @Override
    public VenueModel create(VenueRequest request) {
        VenueModel venue = new VenueModel();
        venue.setVenueName(request.getVenueName());
        venue.setLocation(request.getLocation());
        venueRepository.insert(venue);
        return venue;
    }

    @Override
    public VenueModel update(Long id, VenueRequest request) {
        VenueModel venue = findById(id);
        venue.setVenueName(request.getVenueName());
        venue.setLocation(request.getLocation());
        venueRepository.update(venue);
        return venue;
    }

    @Override
    public void delete(Long id) {
        findById(id);
        venueRepository.deleteById(id);
    }
}