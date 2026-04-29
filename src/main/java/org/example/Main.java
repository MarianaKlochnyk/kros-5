package org.example;

import javax.swing.SwingUtilities;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            CourseWindow window = new CourseWindow();
            window.setVisible(true);
        });
    }
}