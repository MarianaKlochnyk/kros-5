package org.example;

import org.example.data.Course;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.List;

public class CourseManager {
    private List<Course> courses;
    private final String filename = "courses.dat";

    public CourseManager() {
        courses = new ArrayList<>();
        loadFromFile();
    }

    public void addCourse(Course course) {
        courses.add(course);
        saveToFile();
    }

    public void removeCourse(Course course) {
        courses.remove(course);
        saveToFile();
    }

    public void updateCourse(int index, Course course) {
        courses.set(index, course);
        saveToFile();
    }

    public List<Course> getCourses() {
        return courses;
    }

    private void saveToFile() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(filename))) {
            oos.writeObject(courses);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void loadFromFile() {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(filename))) {
            courses = (List<Course>) ois.readObject();
        } catch (Exception e) {
            courses = new ArrayList<>();
        }
    }
}
