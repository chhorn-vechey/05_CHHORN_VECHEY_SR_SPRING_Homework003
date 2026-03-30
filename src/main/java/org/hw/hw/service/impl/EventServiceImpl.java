package org.hw.hw.service.impl;

import lombok.RequiredArgsConstructor;
import org.hw.hw.exception.ResourceNotFoundException;
import org.hw.hw.model.entity.EventModel;
import org.hw.hw.model.request.EventRequest;
import org.hw.hw.repository.EventRepository;
import org.hw.hw.repository.VenueRepository;
import org.hw.hw.service.EventService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EventServiceImpl implements EventService {

    private final EventRepository eventRepository;
    private final VenueRepository venueRepository;

    @Override
    public EventModel findById(Long id) {
        return eventRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Event not found with id: " + id));
    }

    @Override
    public List<EventModel> findAll(int page, int size) {
        int offset = (page - 1) * size;
        return eventRepository.findAllPaged(offset, size);
    }

    @Override
    @Transactional
    public EventModel create(EventRequest request) {
        venueRepository.findById(request.getVenueId())
                .orElseThrow(() -> new ResourceNotFoundException("Venue not found with id: " + request.getVenueId()));

        EventModel event = new EventModel();
        event.setEventName(request.getEventName());
        event.setEventDate(request.getEventDate());
        event.setVenueId(request.getVenueId());
        eventRepository.insert(event);

        if (request.getAttendeeIds() != null && !request.getAttendeeIds().isEmpty()) {
            for (Long attendeeId : request.getAttendeeIds()) {
                eventRepository.insertEventAttendee(event.getEventId(), attendeeId);
            }
        }

        return findById(event.getEventId());
    }

    @Override
    @Transactional
    public EventModel update(Long id, EventRequest request) {
        EventModel event = findById(id);

        venueRepository.findById(request.getVenueId())
                .orElseThrow(() -> new ResourceNotFoundException("Venue not found with id: " + request.getVenueId()));

        event.setEventName(request.getEventName());
        event.setEventDate(request.getEventDate());
        event.setVenueId(request.getVenueId());
        eventRepository.update(event);

        eventRepository.deleteEventAttendeesByEventId(id);

        if (request.getAttendeeIds() != null && !request.getAttendeeIds().isEmpty()) {
            for (Long attendeeId : request.getAttendeeIds()) {
                eventRepository.insertEventAttendee(id, attendeeId);
            }
        }

        return findById(id);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        findById(id);
        eventRepository.deleteEventAttendeesByEventId(id);
        eventRepository.deleteById(id);
    }
}