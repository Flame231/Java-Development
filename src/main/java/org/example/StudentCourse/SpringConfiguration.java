package org.example.StudentCourse;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.stream.IntStream;
import java.util.stream.Stream;

@Configuration
@ComponentScan
public class SpringConfiguration {
    @Bean
    public List<Student> createStudent() {
        List<Student> list = new ArrayList<>();
        for (int i = 0; i < 10; i++) {
            Student student = Student.builder()
                    .name("Имя " + i)
                    .surName("Фамилия " + i)
                    .course("Курс " + i)
                    .rating(new Random().nextDouble())
                    .subjectList(null)
                    .build();
            list.add(student);
        }
        return list;
    }
}