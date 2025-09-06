package org.example;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.util.LinkedHashSet;
import java.util.Set;

@SpringBootApplication
public class Application
{
    public static void main(String[] args)
    {
        SpringApplication.run(Application.class, args);
    }

    @Bean
    CommandLineRunner commandLineRunner(StudentRepository studentRepository)
    {
        return args ->
        {
            Student phil = new Student();
            phil.setFirstName("Phillimon");
            phil.setLastName("Motsinoni");
            phil.setEmail("Motsinoni.p955@gmail.com");
            phil.setAge(23);
            studentRepository.save(phil);
        };
    }

    @Bean
    CommandLineRunner commandLineRunner2(CourseRepository courseRepository)
    {
        return args -> {
            Course firstCourse = new Course();
            firstCourse.setName("Computer Science");
            firstCourse.setPrice(5407.12);
            firstCourse.setYear(2025);

            Course secondCourse = new Course();
            secondCourse.setName("Physical Science");
            secondCourse.setPrice(6581.98);
            secondCourse.setYear(2025);

            Set<Course> courses = new LinkedHashSet<>();
            courses.add(firstCourse);
            courses.add(secondCourse);

            courseRepository.saveAll(courses);
        };
    }
}