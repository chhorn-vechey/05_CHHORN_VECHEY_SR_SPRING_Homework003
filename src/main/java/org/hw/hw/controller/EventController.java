package org.hw.hw.controller;

import lombok.RequiredArgsConstructor;
import org.hw.hw.model.entity.EventModel;
import org.hw.hw.model.request.EventRequest;
import org.hw.hw.model.response.ApiResponse;
import org.hw.hw.service.EventService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/events")
@RequiredArgsConstructor
public class EventController {

    private final EventService eventService;

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<EventModel>> getById(@PathVariable Long id) {
        EventModel event = eventService.findById(id);
        return ResponseEntity.ok(ApiResponse.<EventModel>builder()
                .timestamp(LocalDateTime.now())
                .message("Retrieved event successfully")
                .status(HttpStatus.OK.name())
                .payload(event)
                .build());
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<EventModel>>> getAll(
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "10") int size) {
        List<EventModel> events = eventService.findAll(page, size);
        return ResponseEntity.ok(ApiResponse.<List<EventModel>>builder()
                .timestamp(LocalDateTime.now())
                .message("Retrieved events successfully")
                .status(HttpStatus.OK.name())
                .payload(events)
                .build());
    }

    @PostMapping
    public ResponseEntity<ApiResponse<EventModel>> create(@RequestBody EventRequest request) {
        EventModel event = eventService.create(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.<EventModel>builder()
                .timestamp(LocalDateTime.now())
                .message("Event created successfully")
                .status(HttpStatus.CREATED.name())
                .payload(event)
                .build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<EventModel>> update(@PathVariable Long id, @RequestBody EventRequest request) {
        EventModel event = eventService.update(id, request);
        return ResponseEntity.ok(ApiResponse.<EventModel>builder()
                .timestamp(LocalDateTime.now())
                .message("Event updated successfully")
                .status(HttpStatus.OK.name())
                .payload(event)
                .build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable Long id) {
        eventService.delete(id);
        return ResponseEntity.ok(ApiResponse.<Void>builder()
                .timestamp(LocalDateTime.now())
                .message("Event deleted successfully")
                .status(HttpStatus.OK.name())
                .payload(null)
                .build());
    }
}