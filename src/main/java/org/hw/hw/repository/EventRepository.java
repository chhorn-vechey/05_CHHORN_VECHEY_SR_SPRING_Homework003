package org.hw.hw.repository;

import org.apache.ibatis.annotations.*;
import org.hw.hw.model.entity.AttendeeModel;
import org.hw.hw.model.entity.EventModel;
import org.hw.hw.model.entity.VenueModel;

import java.util.List;
import java.util.Optional;

@Mapper
public interface EventRepository {

    @Results(id = "eventResultMap", value = {
            @Result(property = "eventId", column = "event_id", id = true),
            @Result(property = "eventName", column = "event_name"),
            @Result(property = "eventDate", column = "event_date"),
            @Result(property = "venueId", column = "venue_id"),
            @Result(property = "venue", column = "venue_id", javaType = VenueModel.class,
                    one = @One(select = "org.hw.hw.repository.VenueRepository.findById")),
            @Result(property = "attendees", column = "event_id", javaType = List.class,
                    many = @Many(select = "org.hw.hw.repository.AttendeeRepository.findByEventId"))
    })
    @Select("SELECT * FROM events WHERE event_id = #{eventId}")
    Optional<EventModel> findById(@Param("eventId") Long eventId);

    @Results(id = "eventListResultMap", value = {
            @Result(property = "eventId", column = "event_id", id = true),
            @Result(property = "eventName", column = "event_name"),
            @Result(property = "eventDate", column = "event_date"),
            @Result(property = "venueId", column = "venue_id"),
            @Result(property = "venue", column = "venue_id", javaType = VenueModel.class,
                    one = @One(select = "org.hw.hw.repository.VenueRepository.findById")),
            @Result(property = "attendees", column = "event_id", javaType = List.class,
                    many = @Many(select = "org.hw.hw.repository.AttendeeRepository.findByEventId"))
    })
    @Select("SELECT * FROM events")
    List<EventModel> findAll();

    @ResultMap("eventListResultMap")
    @Select("SELECT * FROM events LIMIT #{limit} OFFSET #{offset}")
    List<EventModel> findAllPaged(@Param("offset") int offset, @Param("limit") int limit);

    @Select("SELECT COUNT(*) FROM events")
    long count();

    @Options(useGeneratedKeys = true, keyProperty = "eventId", keyColumn = "event_id")
    @Insert("INSERT INTO events (event_name, event_date, venue_id) VALUES (#{eventName}, #{eventDate}, #{venueId})")
    void insert(EventModel event);

    @Update("UPDATE events SET event_name = #{eventName}, event_date = #{eventDate}, venue_id = #{venueId} WHERE event_id = #{eventId}")
    void update(EventModel event);

    @Delete("DELETE FROM events WHERE event_id = #{eventId}")
    void deleteById(@Param("eventId") Long eventId);

    @Insert("INSERT INTO event_attendee (event_id, attendee_id) VALUES (#{eventId}, #{attendeeId})")
    void insertEventAttendee(@Param("eventId") Long eventId, @Param("attendeeId") Long attendeeId);

    @Delete("DELETE FROM event_attendee WHERE event_id = #{eventId}")
    void deleteEventAttendeesByEventId(@Param("eventId") Long eventId);
}
