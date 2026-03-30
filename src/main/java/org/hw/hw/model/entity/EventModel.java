package org.hw.hw.model.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class EventModel {
    private Long eventId;
    private String eventName;
    private LocalDate eventDate;
    private Long venueId;
    private VenueModel venue;
    private List<AttendeeModel> attendees;
}
