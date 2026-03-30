package org.hw.hw.repository;

import org.apache.ibatis.annotations.*;
import org.hw.hw.model.entity.AttendeeModel;

import java.util.List;
import java.util.Optional;

@Mapper
public interface AttendeeRepository {

    @Results(id = "attendeeResultMap", value = {
            @Result(property = "attendeeId", column = "attendee_id", id = true),
            @Result(property = "attendeeName", column = "attendee_name"),
            @Result(property = "email", column = "email")
    })
    @Select("SELECT * FROM attendees WHERE attendee_id = #{attendeeId}")
    Optional<AttendeeModel> findById(@Param("attendeeId") Long attendeeId);

    @ResultMap("attendeeResultMap")
    @Select("SELECT * FROM attendees")
    List<AttendeeModel> findAll();

    @ResultMap("attendeeResultMap")
    @Select("SELECT * FROM attendees LIMIT #{limit} OFFSET #{offset}")
    List<AttendeeModel> findAllPaged(@Param("offset") int offset, @Param("limit") int limit);

    @Select("SELECT COUNT(*) FROM attendees")
    long count();

    @ResultMap("attendeeResultMap")
    @Select("SELECT a.* FROM attendees a INNER JOIN event_attendee ea ON a.attendee_id = ea.attendee_id WHERE ea.event_id = #{eventId}")
    List<AttendeeModel> findByEventId(@Param("eventId") Long eventId);

    @Options(useGeneratedKeys = true, keyProperty = "attendeeId", keyColumn = "attendee_id")
    @Insert("INSERT INTO attendees (attendee_name, email) VALUES (#{attendeeName}, #{email})")
    void insert(AttendeeModel attendee);

    @Update("UPDATE attendees SET attendee_name = #{attendeeName}, email = #{email} WHERE attendee_id = #{attendeeId}")
    void update(AttendeeModel attendee);

    @Delete("DELETE FROM attendees WHERE attendee_id = #{attendeeId}")
    void deleteById(@Param("attendeeId") Long attendeeId);
}
