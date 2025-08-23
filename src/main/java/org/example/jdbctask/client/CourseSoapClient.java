package org.example.jdbctask.client;

import org.example.jdbctask.dto.CourseDTO;
import org.example.jdbctask.ws.client.GetCourseSoapResponse;
import org.springframework.ws.client.core.support.WebServiceGatewaySupport;
import org.springframework.oxm.jaxb.Jaxb2Marshaller;

public class CourseSoapClient extends WebServiceGatewaySupport {
    public CourseSoapClient(String uri) {
        Jaxb2Marshaller marshaller = new Jaxb2Marshaller();
        marshaller.setContextPath("org.example.jdbctask.ws.client");
        setMarshaller(marshaller);
        setUnmarshaller(marshaller);
        setDefaultUri(uri);
    }
}
