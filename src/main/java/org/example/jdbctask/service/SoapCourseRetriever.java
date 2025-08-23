package org.example.jdbctask.service;

import jakarta.xml.ws.BindingProvider;
import org.example.jdbctask.dto.CourseDTO;
import org.example.jdbctask.ws.client.CourseSoap;
import org.example.jdbctask.ws.client.CourseSoapPortType;
import org.example.jdbctask.ws.client.CourseSoapService;
import org.example.jdbctask.ws.client.GetCourseSoapResponse;
import org.springframework.boot.autoconfigure.condition.ConditionalOnExpression;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@ConditionalOnExpression("'${course.source:db}'=='soap'")
public class SoapCourseRetriever implements CourseRetriever {
    private final CourseSoapPortType port;

    public SoapCourseRetriever() {
        CourseSoapService service = new CourseSoapService();
        this.port = service.getCourseSoapPort();
        ((BindingProvider) port).getRequestContext().put(BindingProvider.ENDPOINT_ADDRESS_PROPERTY, "http://localhost:8088/mockCourseSoapBinding");
    }

    @Override
    public List<CourseDTO> getCourses() {
        GetCourseSoapResponse response = port.getCourseSoap(null);

        List<CourseSoap> courses = response.getCoursesSoap().getCourseSoap();

        return courses.stream()
                .map(c -> new CourseDTO(c.getId(), c.getName(), c.getDescription(), c.getCredit()))
                .collect(Collectors.toList());
    }
}
