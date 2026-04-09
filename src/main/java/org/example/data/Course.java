package org.example.data;

import java.awt.*;
import java.io.Serializable;

public abstract class Course implements Serializable {
    protected String courseName;
    protected int duration;
    protected String wayVisiting;

    public Course (String courseName, int duration, String wayVisiting) {
        this.courseName = courseName;
        this.duration = duration;
        this.wayVisiting = wayVisiting;
    }

    public String getCourseName() {
        return courseName;
    }

    public void setCourseName(String courseName) {
        this.courseName = courseName;
    }

    public int getDuration() {
        return duration;
    }

    public void setDuration(int duration) {
        this.duration = duration;
    }

    public String getWayVisiting() {
        return wayVisiting;
    }

    public void setWayVisiting(String wayVisiting) {
        this.wayVisiting = wayVisiting;
    }

    public abstract String getDetails();
}
