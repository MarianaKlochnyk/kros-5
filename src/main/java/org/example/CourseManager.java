package org.example;

import org.example.data.Course;
import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class CourseManager {
    private List<Course> courses = new ArrayList<>();
    private final String filename = "courses.dat";

    public CourseManager() {
        loadFromFile();
    }

    public void addCourse(Course course) {
        courses.add(course);
        saveToFile();
    }

    public void removeCourse(int index) {
        if (index >= 0 && index < courses.size()) {
            courses.remove(index);
            saveToFile();
        }
    }

    public List<Course> getCourses() {
        return courses;
    }

    public void saveToFile() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(filename))) {
            oos.writeObject(courses);
        } catch (IOException e) { e.printStackTrace(); }
    }

    private void loadFromFile() {
        File file = new File(filename);
        if (file.exists()) {
            try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(filename))) {
                courses = (List<Course>) ois.readObject();
            } catch (Exception e) { courses = new ArrayList<>(); }
        }
    }
}