package org.example.jdbctask.mapper;

import org.example.jdbctask.dto.RatingDTO;
import org.example.jdbctask.entity.Rating;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface RatingMapper {
    RatingMapper INSTANCE = Mappers.getMapper(RatingMapper.class);

    RatingDTO ratingToDto(Rating rating);
    Rating dtoToRating(RatingDTO ratingDTO);
}
