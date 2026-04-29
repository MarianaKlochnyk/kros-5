package org.example;

import org.example.data.Course;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class CourseWindow extends JFrame {
    private CourseManager manager = new CourseManager();
    private DefaultTableModel tableModel;
    private JTable table;

    public CourseWindow() {
        setTitle("Система зарахування");
        setSize(700, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        String[] columns = {"Назва", "Деталі"};
        tableModel = new DefaultTableModel(columns, 0);
        table = new JTable(tableModel);

        add(new JScrollPane(table), BorderLayout.CENTER);

        JButton btnDelete = new JButton("Видалити обране");
        btnDelete.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row != -1) {
                manager.removeCourse(row);
                updateTable();
            }
        });

        add(btnDelete, BorderLayout.SOUTH);
        updateTable();
    }

    public void updateTable() {
        tableModel.setRowCount(0);
        for (Course c : manager.getCourses()) {
            tableModel.addRow(new Object[]{c.getCourseName(), c.getDetails()});
        }
    }
}