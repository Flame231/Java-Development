package org.example.StudentCourse;

import lombok.Getter;
import lombok.Setter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;
@Getter
@Component
public class Course {
    private String courseName;
    private List<Student> studentList;

    @Autowired
    public void setStudentList(List<Student> studentList) {
        this.studentList = studentList;
    }

    public void print() {
        studentList.stream().forEach(e -> {
            System.out.println("Имя студента: " + e.getName() + ", Фамилия студента: " + e.getSurName());
        });
    }
}
