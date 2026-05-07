import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

// Student class
class Student {
    private int rollNumber;
    private String name;
    private double marks;

    public Student(int rollNumber, String name, double marks) {
        this.rollNumber = rollNumber;
        this.name = name;
        this.marks = marks;
    }

    public int getRollNumber() {
        return this.rollNumber;
    }

    public void updateDetails(int rollNumber, String name, double marks) {
        this.rollNumber = rollNumber;
        this.name = name;
        this.marks = marks;
    }

    public String getDetails() {
        return "Roll: " + this.rollNumber + ", Name: " + this.name + ", Marks: " + this.marks;
    }
}

// Main UI
public class Main {
    private static ArrayList<Student> students = new ArrayList<>();

    public static void main(String[] args) {

        JFrame frame = new JFrame("Student Management System");
        frame.setSize(500, 450);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new FlowLayout());

        // Title
        JLabel title = new JLabel("Student Management System");
        title.setFont(new Font("Arial", Font.BOLD, 18));

        JTextField rollField = new JTextField(15);
        JTextField nameField = new JTextField(15);
        JTextField marksField = new JTextField(15);

        JTextArea outputArea = new JTextArea(10, 35);
        outputArea.setEditable(false);

        JButton addButton = new JButton("Add Student");
        JButton updateButton = new JButton("Update Student");
        JButton viewButton = new JButton("View Students");

        // Add components
        frame.add(title);
        frame.add(new JLabel("Roll Number:"));
        frame.add(rollField);

        frame.add(new JLabel("Name:"));
        frame.add(nameField);

        frame.add(new JLabel("Marks:"));
        frame.add(marksField);

        frame.add(addButton);
        frame.add(updateButton);
        frame.add(viewButton);
        frame.add(new JScrollPane(outputArea));

        // Function to clear fields
        Runnable clearFields = () -> {
            rollField.setText("");
            nameField.setText("");
            marksField.setText("");
        };

        // Add Student
        addButton.addActionListener(e -> {
            try {
                int roll = Integer.parseInt(rollField.getText());
                String name = nameField.getText();
                double marks = Double.parseDouble(marksField.getText());

                students.add(new Student(roll, name, marks));

                JOptionPane.showMessageDialog(frame, "Student Added Successfully!");
                clearFields.run();

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(frame, "Invalid Input!", "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        // View Students
        viewButton.addActionListener(e -> {
            outputArea.setText("");
            if (students.isEmpty()) {
                outputArea.setText("No students found.");
            } else {
                for (Student s : students) {
                    outputArea.append(s.getDetails() + "\n");
                }
            }
        });

        // Update Student
        updateButton.addActionListener(e -> {
            try {
                int roll = Integer.parseInt(rollField.getText());
                String name = nameField.getText();
                double marks = Double.parseDouble(marksField.getText());

                boolean found = false;

                for (Student s : students) {
                    if (s.getRollNumber() == roll) {
                        s.updateDetails(roll, name, marks);
                        JOptionPane.showMessageDialog(frame, "Student Updated Successfully!");
                        clearFields.run();
                        found = true;
                        break;
                    }
                }

                if (!found) {
                    JOptionPane.showMessageDialog(frame, "Student not found!");
                }

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(frame, "Invalid Input!", "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        frame.setVisible(true);
    }
}