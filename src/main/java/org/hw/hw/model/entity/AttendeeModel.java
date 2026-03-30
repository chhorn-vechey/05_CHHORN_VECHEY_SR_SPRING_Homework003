package org.hw.hw.model.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class AttendeeModel {
    private Long attendeeId;
    private String attendeeName;
    private String email;
}
