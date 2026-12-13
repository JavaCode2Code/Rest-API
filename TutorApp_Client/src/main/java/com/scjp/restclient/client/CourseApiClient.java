package com.scjp.restclient.client;

import com.scjp.restclient.model.Course;
import jakarta.ws.rs.WebApplicationException;
import jakarta.ws.rs.client.Client;
import jakarta.ws.rs.client.Entity;
import jakarta.ws.rs.client.Invocation;
import jakarta.ws.rs.client.WebTarget;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.util.Arrays;
import java.util.List;
import java.util.Objects;

@Component
public class CourseApiClient {

    private final WebTarget coursesTarget;

    public CourseApiClient(Client client,
                           @Value("${courses.api.base-url:http://localhost:8080/api/courses}") String baseUrl) {
        this.coursesTarget = client.target(baseUrl);
    }

    public List<Course> getAllCourses() {
        try (Response response = coursesTarget.request(MediaType.APPLICATION_JSON_TYPE).get()) {
            ensureSuccessful(response);
            return Arrays.asList(response.readEntity(Course[].class));
        }
    }

    public Course getCourseById(Long id) {
        try (Response response = courseTarget(id).request(MediaType.APPLICATION_JSON_TYPE).get()) {
            ensureSuccessful(response);
            return response.readEntity(Course.class);
        }
    }

    public Course createCourse(Course course) {
        Objects.requireNonNull(course, "course must not be null");
        try (Response response = coursesTarget.request(MediaType.APPLICATION_JSON_TYPE)
                .post(Entity.entity(course, MediaType.APPLICATION_JSON_TYPE))) {
            ensureSuccessful(response);
            return response.readEntity(Course.class);
        }
    }

    public Course updateCourse(Long id, Course course) {
        Objects.requireNonNull(course, "course must not be null");
        try (Response response = courseTarget(id).request(MediaType.APPLICATION_JSON_TYPE)
                .put(Entity.entity(course, MediaType.APPLICATION_JSON_TYPE))) {
            ensureSuccessful(response);
            return response.readEntity(Course.class);
        }
    }

    public void deleteCourse(Long id) {
        try (Response response = courseTarget(id).request().delete()) {
            ensureSuccessful(response);
        }
    }

    private WebTarget courseTarget(Long id) {
        Objects.requireNonNull(id, "id must not be null");
        return coursesTarget.path("{id}").resolveTemplate("id", id);
    }

    private void ensureSuccessful(Response response) {
        if (response.getStatusInfo().getFamily() != Response.Status.Family.SUCCESSFUL) {
            String body = response.hasEntity() ? response.readEntity(String.class) : "";
            String message = "Courses API returned HTTP " + response.getStatus();
            if (!body.isBlank()) {
                message += ": " + body;
            }
            throw new WebApplicationException(message, response.getStatus());
        }
    }
}
