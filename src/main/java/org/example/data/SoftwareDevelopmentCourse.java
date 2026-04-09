package org.example.data;

public class SoftwareDevelopmentCourse extends Course {
    private String mainLanguage;
    private boolean hasProject;

    public SoftwareDevelopmentCourse (String courseName, int duration, String wayVisiting, String mainLanguage, boolean hasProject) {
        super (courseName, duration, wayVisiting);
        this.mainLanguage = mainLanguage;
        this.hasProject = hasProject;
    }

    public String getMainLanguage() {
        return mainLanguage;
    }

    public void setMainLanguage(String mainLanguage) {
        this.mainLanguage = mainLanguage;
    }

    public boolean getHasProject() {
        return hasProject;
    }

    public void setHasProject(boolean hasProject) {
        this.hasProject = hasProject;
    }

    @Override
    public String getDetails() {
        return "Розробка ПЗ: " + courseName +
                ", тривалість: " + duration + " тижнів" +
                ", відвідування: " + wayVisiting +
                ", основна мова: " + mainLanguage +
                ", проект: " + (hasProject ? "так" : "ні");
    }
}
