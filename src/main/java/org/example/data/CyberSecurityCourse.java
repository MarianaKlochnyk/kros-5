package org.example.data;

public class CyberSecurityCourse extends Course{
    private int amountTasks;
    private boolean hasLab;

    public CyberSecurityCourse (String courseName, int duration, String wayVisiting, int amountTasks, boolean hasLab) {
        super(courseName,duration,wayVisiting);
        this.amountTasks = amountTasks;
        this.hasLab = hasLab;
    }

    public int getAmountTasks() {
        return amountTasks;
    }

     public void setAmountTasks(int amountTasks) {
        this.amountTasks = amountTasks;
     }

     public boolean getHasLab() {
        return hasLab;
     }

     public void setHasLab(boolean hasLab) {
        this.hasLab = hasLab;
     }

    @Override
    public String getDetails() {
        return "Кібербезпека: " + courseName +
                ", тривалість: " + duration + " тижнів" +
                ", відвідування: " + wayVisiting +
                ", кількість завдань: " + amountTasks +
                ", лабораторна: " + (hasLab ? "так" : "ні");
    }
}
