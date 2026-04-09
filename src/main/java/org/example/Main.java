package org.example;

import org.example.data.AdministrationCourse;
import org.example.data.Course;
import org.example.data.CyberSecurityCourse;
import org.example.data.SoftwareDevelopmentCourse;

import javax.swing.*;
public class Main {
    public static void main (String[] args) {
        CourseManager manager = new CourseManager();

        Course admin = new AdministrationCourse("Організація баз даних", 10, "офлайн", false);
        Course development = new SoftwareDevelopmentCourse("Java для початківців", 12, "офлайн", "Java",  true);
        Course cyber = new CyberSecurityCourse("Основи кібербезпеки", 10, "онлайн", 15, true);

        manager.addCourse(admin);
        manager.addCourse(development);
        manager.addCourse(cyber);

        for (Course c: manager.getCourses()) {
            System.out.println(c.getDetails());
        }
    }
}