package ui;

import model.Student;
import service.GradeService;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class GradeTrackerGUI extends JFrame {
    private final List<Student> studentList = new ArrayList<>();
    private final GradeService gradeService = new GradeService();
    
    private final JTextField nameField;
    private final JTextField scoreField;
    private final JTable studentTable;
    private final DefaultTableModel tableModel;
    private final JLabel averageLabel;
    private final JLabel highestLabel;
    private final JLabel lowestLabel;

    public GradeTrackerGUI() {
        setTitle("Modular Student Grade Tracker");
        setSize(550, 450);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        JPanel inputPanel = new JPanel(new GridLayout(2, 3, 5, 5));
        inputPanel.setBorder(BorderFactory.createTitledBorder("Add Student Data"));

        inputPanel.add(new JLabel("  Student Name:"));
        nameField = new JTextField();
        inputPanel.add(nameField);

        JButton addButton = new JButton("Add Student");
        inputPanel.add(addButton);

        inputPanel.add(new JLabel("  Student Score:"));
        scoreField = new JTextField();
        inputPanel.add(scoreField);

        JButton clearButton = new JButton("Clear All");
        inputPanel.add(clearButton);
        add(inputPanel, BorderLayout.NORTH);

        String[] columns = {"Student Name", "Score"};
        tableModel = new DefaultTableModel(columns, 0);
        studentTable = new JTable(tableModel);
        add(new JScrollPane(studentTable), BorderLayout.CENTER);

        JPanel summaryPanel = new JPanel(new GridLayout(3, 1, 5, 5));
        summaryPanel.setBorder(BorderFactory.createTitledBorder("Summary Report"));

        averageLabel = new JLabel("Average Score: N/A");
        highestLabel = new JLabel("Highest Score: N/A");
        lowestLabel = new JLabel("Lowest Score: N/A");

        summaryPanel.add(averageLabel);
        summaryPanel.add(highestLabel);
        summaryPanel.add(lowestLabel);
        add(summaryPanel, BorderLayout.SOUTH);

        addButton.addActionListener(e -> processInput());
        clearButton.addActionListener(e -> resetSystem());
    }

    private void processInput() {
        String name = nameField.getText().trim();
        String scoreStr = scoreField.getText().trim();

        if (name.isEmpty() || scoreStr.isEmpty()) {
            showError("Please complete both input fields.");
            return;
        }

        try {
            double score = Double.parseDouble(scoreStr);
            if (score < 0 || score > 100) {
                showError("Score must remain between 0 and 100.");
                return;
            }

            studentList.add(new Student(name, score));
            tableModel.addRow(new Object[]{name, score});
            
            refreshSummary();
            clearInputForm();

        } catch (NumberFormatException ex) {
            showError("Please supply a valid numerical value for score.");
        }
    }

    private void refreshSummary() {
        if (studentList.isEmpty()) return;

        double avg = gradeService.calculateAverage(studentList);
        Student high = gradeService.findHighest(studentList);
        Student low = gradeService.findLowest(studentList);

        averageLabel.setText(String.format("Average Score: %.2f", avg));
        highestLabel.setText(String.format("Highest Score: %.2f (%s)", high.getScore(), high.getName()));
        lowestLabel.setText(String.format("Lowest Score: %.2f (%s)", low.getScore(), low.getName()));
    }

    private void clearInputForm() {
        nameField.setText("");
        scoreField.setText("");
        nameField.requestFocus();
    }

    private void resetSystem() {
        studentList.clear();
        tableModel.setRowCount(0);
        averageLabel.setText("Average Score: N/A");
        highestLabel.setText("Highest Score: N/A");
        lowestLabel.setText("Lowest Score: N/A");
    }

    private void showError(String message) {
        JOptionPane.showMessageDialog(this, message, "Input Validation Error", JOptionPane.ERROR_MESSAGE);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new GradeTrackerGUI().setVisible(true));
    }
}
