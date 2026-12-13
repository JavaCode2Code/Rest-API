package com.scjp.restclient;

import com.scjp.restclient.client.CourseApiClient;
import com.scjp.restclient.model.Course;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

import java.math.BigDecimal;

@SpringBootApplication
public class TutorAppClientApplication {
    public static void main(String[] args) {
        ConfigurableApplicationContext conext = SpringApplication.run(TutorAppClientApplication.class, args);
         CourseApiClient courseApiClient;
         courseApiClient = conext.getBean(CourseApiClient.class);
        for (Course allCours : courseApiClient.getAllCourses()) {
           System.out.println(allCours.getId()+" Name "+allCours.getName());
        }
        //courseApiClient.deleteCourse(5l);
        Course course= new Course();
        course.setName("Rag-pipe");
        course.setPrice(BigDecimal.valueOf(15000));
        course.setRating(4.7);
        course.setTaughtBy("Durga");
        //courseApiClient.createCourse(course);
       // courseApiClient.updateCourse(6l,course);
    }

}
