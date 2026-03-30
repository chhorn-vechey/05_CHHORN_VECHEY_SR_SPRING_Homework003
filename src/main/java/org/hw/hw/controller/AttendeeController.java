package org.hw.hw.controller;

import lombok.RequiredArgsConstructor;
import org.hw.hw.model.entity.AttendeeModel;
import org.hw.hw.model.request.AttendeeRequest;
import org.hw.hw.model.response.ApiResponse;
import org.hw.hw.service.AttendeeService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/attendees")
@RequiredArgsConstructor
public class AttendeeController {

    private final AttendeeService attendeeService;

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<AttendeeModel>> getById(@PathVariable Long id) {
        AttendeeModel attendee = attendeeService.findById(id);
        return ResponseEntity.ok(ApiResponse.<AttendeeModel>builder()
                .timestamp(LocalDateTime.now())
                .message("Retrieved attendee successfully")
                .status(HttpStatus.OK.name())
                .payload(attendee)
                .build());
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<AttendeeModel>>> getAll(
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "10") int size) {
        List<AttendeeModel> attendees = attendeeService.findAll(page, size);
        return ResponseEntity.ok(ApiResponse.<List<AttendeeModel>>builder()
                .timestamp(LocalDateTime.now())
                .message("Retrieved attendees successfully")
                .status(HttpStatus.OK.name())
                .payload(attendees)
                .build());
    }

    @PostMapping
    public ResponseEntity<ApiResponse<AttendeeModel>> create(@RequestBody AttendeeRequest request) {
        AttendeeModel attendee = attendeeService.create(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.<AttendeeModel>builder()
                .timestamp(LocalDateTime.now())
                .message("Attendee created successfully")
                .status(HttpStatus.CREATED.name())
                .payload(attendee)
                .build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<AttendeeModel>> update(@PathVariable Long id, @RequestBody AttendeeRequest request) {
        AttendeeModel attendee = attendeeService.update(id, request);
        return ResponseEntity.ok(ApiResponse.<AttendeeModel>builder()
                .timestamp(LocalDateTime.now())
                .message("Attendee updated successfully")
                .status(HttpStatus.OK.name())
                .payload(attendee)
                .build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable Long id) {
        attendeeService.delete(id);
        return ResponseEntity.ok(ApiResponse.<Void>builder()
                .timestamp(LocalDateTime.now())
                .message("Attendee deleted successfully")
                .status(HttpStatus.OK.name())
                .payload(null)
                .build());
    }
}