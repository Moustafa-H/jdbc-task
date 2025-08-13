package org.example.jdbctask.mapper;

import org.example.jdbctask.dto.AssessmentDTO;
import org.example.jdbctask.entity.Assessment;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper(uses = { CourseMapper.class })
public interface AssessmentMapper {
    AssessmentMapper INSTANCE = Mappers.getMapper(AssessmentMapper.class);

    AssessmentDTO assessmentToDto(Assessment assessment);
    Assessment dtoToAssessment(AssessmentDTO assessmentDTO);
}
