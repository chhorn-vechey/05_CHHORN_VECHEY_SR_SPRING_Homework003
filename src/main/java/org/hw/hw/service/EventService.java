package org.hw.hw.service;

import org.hw.hw.model.entity.EventModel;
import org.hw.hw.model.request.EventRequest;

import java.util.List;

public interface EventService {
    EventModel findById(Long id);
    List<EventModel> findAll(int page, int size);
    EventModel create(EventRequest request);
    EventModel update(Long id, EventRequest request);
    void delete(Long id);
}