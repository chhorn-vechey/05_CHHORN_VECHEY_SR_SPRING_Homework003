package org.hw.hw.service.impl;

import lombok.RequiredArgsConstructor;
import org.hw.hw.exception.ResourceNotFoundException;
import org.hw.hw.model.entity.AttendeeModel;
import org.hw.hw.model.request.AttendeeRequest;
import org.hw.hw.repository.AttendeeRepository;
import org.hw.hw.service.AttendeeService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AttendeeServiceImpl implements AttendeeService {

    private final AttendeeRepository attendeeRepository;

    @Override
    public AttendeeModel findById(Long id) {
        return attendeeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Attendee not found with id: " + id));
    }

    @Override
    public List<AttendeeModel> findAll(int page, int size) {
        int offset = (page - 1) * size;
        return attendeeRepository.findAllPaged(offset, size);
    }

    @Override
    public AttendeeModel create(AttendeeRequest request) {
        AttendeeModel attendee = new AttendeeModel();
        attendee.setAttendeeName(request.getAttendeeName());
        attendee.setEmail(request.getEmail());
        attendeeRepository.insert(attendee);
        return attendee;
    }

    @Override
    public AttendeeModel update(Long id, AttendeeRequest request) {
        AttendeeModel attendee = findById(id);
        attendee.setAttendeeName(request.getAttendeeName());
        attendee.setEmail(request.getEmail());
        attendeeRepository.update(attendee);
        return attendee;
    }

    @Override
    public void delete(Long id) {
        findById(id);
        attendeeRepository.deleteById(id);
    }
}