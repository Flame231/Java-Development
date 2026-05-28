package org.example.StudentCourse;

import lombok.Getter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.util.List;

@Getter
@Component
public class Course {
    private String courseName;
    private List<Student> studentList;

    public Course(@Value("Имя курса") String courseName, List<Student> studentList) {
        this.courseName = courseName;
        this.studentList = studentList;
    }

    public void print() {
        studentList.stream().forEach(e -> {
            System.out.println("Имя студента: " + e.getName() + ", Фамилия студента: " + e.getSurName());
        });
    }
}
