package org.hw.hw.service;

import org.hw.hw.model.entity.AttendeeModel;
import org.hw.hw.model.request.AttendeeRequest;

import java.util.List;

public interface AttendeeService {
    AttendeeModel findById(Long id);
    List<AttendeeModel> findAll(int page, int size);
    AttendeeModel create(AttendeeRequest request);
    AttendeeModel update(Long id, AttendeeRequest request);
    void delete(Long id);
}