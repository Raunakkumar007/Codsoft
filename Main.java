import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Main {

    public static void main(String[] args) {

        JFrame frame = new JFrame("Student Grade Calculator");
        frame.setSize(450, 550);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(null);

        Font labelFont = new Font("Arial", Font.BOLD, 14);
        Font fieldFont = new Font("Arial", Font.PLAIN, 16);

        JLabel nameLabel = new JLabel("Student Name:");
        nameLabel.setBounds(30, 30, 150, 25);
        nameLabel.setFont(labelFont);
        frame.add(nameLabel);

        JTextField nameField = new JTextField();
        nameField.setBounds(180, 30, 220, 30); // bada field
        nameField.setFont(fieldFont);
        frame.add(nameField);

        // Subject 1
        JTextField sub1 = new JTextField();
        sub1.setBounds(180, 80, 220, 35); // bada field
        sub1.setFont(fieldFont);
        sub1.setBorder(BorderFactory.createTitledBorder("Subject 1 Marks"));
        frame.add(sub1);

        // Subject 2
        JTextField sub2 = new JTextField();
        sub2.setBounds(180, 130, 220, 35); // bada field
        sub2.setFont(fieldFont);
        sub2.setBorder(BorderFactory.createTitledBorder("Subject 2 Marks"));
        frame.add(sub2);

        // Subject 3
        JTextField sub3 = new JTextField();
        sub3.setBounds(180, 180, 220, 35); // bada field
        sub3.setFont(fieldFont);
        sub3.setBorder(BorderFactory.createTitledBorder("Subject 3 Marks"));
        frame.add(sub3);

        JButton calculateBtn = new JButton("Calculate");
        calculateBtn.setBounds(140, 240, 150, 35); // bada button
        calculateBtn.setFont(labelFont);
        frame.add(calculateBtn);

        JTextArea resultArea = new JTextArea();
        resultArea.setBounds(50, 300, 350, 180);
        resultArea.setEditable(false);
        resultArea.setFont(new Font("Arial", Font.PLAIN, 16)); // readable
        resultArea.setBorder(BorderFactory.createLineBorder(Color.BLACK));
        frame.add(resultArea);

        calculateBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    int[] marks = {
                            Integer.parseInt(sub1.getText()),
                            Integer.parseInt(sub2.getText()),
                            Integer.parseInt(sub3.getText())
                    };

                    Student student = new Student(nameField.getText(), marks);

                    int total = student.getTotalMarks();
                    double percentage = student.getAveragePercentage();
                    String grade = GradeCalculator.calculateGrade(percentage);
                    String status = GradeCalculator.getStatus(percentage);

                    String data = "Student Name: " + student.getName()
                            + "\nTotal Marks: " + total
                            + "\nAverage Percentage: " + String.format("%.2f", percentage) + "%"
                            + "\nGrade: " + grade
                            + "\nStatus: " + status
                            + "\n";

                    resultArea.setText(data);

                    FileManager.saveResult(data);

                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(frame,
                            "Please enter valid numeric marks!",
                            "Input Error",
                            JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        frame.setVisible(true);
    }
}