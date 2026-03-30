package org.hw.hw.repository;

import org.apache.ibatis.annotations.*;
import org.hw.hw.model.entity.VenueModel;

import java.util.List;
import java.util.Optional;

@Mapper
public interface VenueRepository {

    @Results(id = "venueResultMap", value = {
            @Result(property = "venueId", column = "venue_id", id = true),
            @Result(property = "venueName", column = "venue_name"),
            @Result(property = "location", column = "location")
    })
    @Select("SELECT * FROM venues WHERE venue_id = #{venueId}")
    Optional<VenueModel> findById(@Param("venueId") Long venueId);

    @ResultMap("venueResultMap")
    @Select("SELECT * FROM venues")
    List<VenueModel> findAll();

    @ResultMap("venueResultMap")
    @Select("SELECT * FROM venues LIMIT #{limit} OFFSET #{offset}")
    List<VenueModel> findAllPaged(@Param("offset") int offset, @Param("limit") int limit);

    @Select("SELECT COUNT(*) FROM venues")
    long count();

    @Options(useGeneratedKeys = true, keyProperty = "venueId", keyColumn = "venue_id")
    @Insert("INSERT INTO venues (venue_name, location) VALUES (#{venueName}, #{location})")
    void insert(VenueModel venue);

    @Update("UPDATE venues SET venue_name = #{venueName}, location = #{location} WHERE venue_id = #{venueId}")
    void update(VenueModel venue);

    @Delete("DELETE FROM venues WHERE venue_id = #{venueId}")
    void deleteById(@Param("venueId") Long venueId);
}
