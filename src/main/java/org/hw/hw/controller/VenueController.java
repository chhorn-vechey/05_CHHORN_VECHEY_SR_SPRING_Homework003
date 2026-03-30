package org.hw.hw.controller;

import lombok.RequiredArgsConstructor;
import org.hw.hw.model.entity.VenueModel;
import org.hw.hw.model.request.VenueRequest;
import org.hw.hw.model.response.ApiResponse;
import org.hw.hw.service.VenueService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/venues")
@RequiredArgsConstructor
public class VenueController {

    private final VenueService venueService;

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<VenueModel>> getById(@PathVariable Long id) {
        VenueModel venue = venueService.findById(id);
        return ResponseEntity.ok(ApiResponse.<VenueModel>builder()
                .timestamp(LocalDateTime.now())
                .message("Retrieved venue successfully")
                .status(HttpStatus.OK.name())
                .payload(venue)
                .build());
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<VenueModel>>> getAll(
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "10") int size) {
        List<VenueModel> venues = venueService.findAll(page, size);
        return ResponseEntity.ok(ApiResponse.<List<VenueModel>>builder()
                .timestamp(LocalDateTime.now())
                .message("Retrieved venues successfully")
                .status(HttpStatus.OK.name())
                .payload(venues)
                .build());
    }

    @PostMapping
    public ResponseEntity<ApiResponse<VenueModel>> create(@RequestBody VenueRequest request) {
        VenueModel venue = venueService.create(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.<VenueModel>builder()
                .timestamp(LocalDateTime.now())
                .message("Venue created successfully")
                .status(HttpStatus.CREATED.name())
                .payload(venue)
                .build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<VenueModel>> update(@PathVariable Long id, @RequestBody VenueRequest request) {
        VenueModel venue = venueService.update(id, request);
        return ResponseEntity.ok(ApiResponse.<VenueModel>builder()
                .timestamp(LocalDateTime.now())
                .message("Venue updated successfully")
                .status(HttpStatus.OK.name())
                .payload(venue)
                .build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable Long id) {
        venueService.delete(id);
        return ResponseEntity.ok(ApiResponse.<Void>builder()
                .timestamp(LocalDateTime.now())
                .message("Venue deleted successfully")
                .status(HttpStatus.OK.name())
                .payload(null)
                .build());
    }
}