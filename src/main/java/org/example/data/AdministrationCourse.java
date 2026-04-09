package org.example.data;
import java.awt.*;

public class AdministrationCourse extends Course {
    private boolean hasLab;
    public AdministrationCourse (String courseName, int duration, String wayVisiting, boolean hasLab) {
        super (courseName, duration, wayVisiting);
        this.hasLab = hasLab;
    }

    public boolean getHasLab() {
        return hasLab;
    }

    public void setHasLab(boolean hasLab) {
        this.hasLab = hasLab;
    }

    @Override
    public String getDetails() {
        return "Адміністрування: " + courseName +
                ", тривалість: " + duration + " тижнів" +
                ", відвідування: " + wayVisiting +
                ", лабораторії: " + (hasLab ? "так" : "ні");
    }
}
