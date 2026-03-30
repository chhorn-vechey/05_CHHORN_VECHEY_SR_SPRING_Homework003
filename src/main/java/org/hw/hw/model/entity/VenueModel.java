package org.hw.hw.model.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class VenueModel {
    private Long venueId;
    private String venueName;
    private String location;
}
