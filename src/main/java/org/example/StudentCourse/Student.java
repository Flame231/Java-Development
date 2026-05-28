package org.example.StudentCourse;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
@Getter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class Student {

    private String name;
    private String surName;
    private String course;
    private double rating;
    private List<String> subjectList;

}
