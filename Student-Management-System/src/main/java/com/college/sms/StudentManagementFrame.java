package com.college.sms;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.SQLException;
import java.util.List;

public class StudentManagementFrame extends JFrame {
    private final StudentDAO dao = new StudentDAO();
    private final JTextField rollField = new JTextField(15);
    private final JTextField nameField = new JTextField(15);
    private final JTextField emailField = new JTextField(15);
    private final JTextField phoneField = new JTextField(15);
    private final JTextField courseField = new JTextField(15);
    private final JComboBox<Integer> semesterBox = new JComboBox<>(
            new Integer[]{1,2,3,4,5,6,7,8});
    private final JComboBox<String> genderBox = new JComboBox<>(
            new String[]{"Not specified", "Male", "Female", "Other"});
    private final JTextArea addressArea = new JTextArea(3, 15);
    private final JTextField searchField = new JTextField(18);
    private final DefaultTableModel model = new DefaultTableModel(
            new String[]{"ID", "Roll No", "Name", "Email", "Phone", "Course", "Semester", "Gender", "Address"}, 0) {
        @Override public boolean isCellEditable(int row, int column) { return false; }
    };
    private final JTable table = new JTable(model);
    private int selectedId = -1;

    public StudentManagementFrame() {
        setTitle("Student Management System");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1120, 680);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        JLabel heading = new JLabel("STUDENT MANAGEMENT SYSTEM", SwingConstants.CENTER);
        heading.setFont(new Font("Arial", Font.BOLD, 24));
        heading.setBorder(BorderFactory.createEmptyBorder(14, 8, 8, 8));
        add(heading, BorderLayout.NORTH);

        JPanel left = buildForm();
        JPanel right = buildTablePanel();
        add(left, BorderLayout.WEST);
        add(right, BorderLayout.CENTER);

        table.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() && table.getSelectedRow() >= 0) loadSelected();
        });
        refreshTable();
    }

    private JPanel buildForm() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBorder(BorderFactory.createTitledBorder("Student Details"));
        panel.setPreferredSize(new Dimension(340, 0));
        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(5, 7, 5, 7);
        c.fill = GridBagConstraints.HORIZONTAL;
        c.weightx = 1;
        int row = 0;
        addField(panel, c, row++, "Roll Number", rollField);
        addField(panel, c, row++, "Full Name", nameField);
        addField(panel, c, row++, "Email", emailField);
        addField(panel, c, row++, "Phone", phoneField);
        addField(panel, c, row++, "Course", courseField);
        addField(panel, c, row++, "Semester", semesterBox);
        addField(panel, c, row++, "Gender", genderBox);
        c.gridx = 0; c.gridy = row; c.weightx = 0;
        panel.add(new JLabel("Address"), c);
        c.gridx = 1; c.weightx = 1;
        addressArea.setLineWrap(true);
        panel.add(new JScrollPane(addressArea), c);

        JPanel buttons = new JPanel(new GridLayout(2, 2, 7, 7));
        JButton add = new JButton("Add");
        JButton update = new JButton("Update");
        JButton delete = new JButton("Delete");
        JButton clear = new JButton("Clear");
        add.addActionListener(e -> addStudent());
        update.addActionListener(e -> updateStudent());
        delete.addActionListener(e -> deleteStudent());
        clear.addActionListener(e -> clearForm());
        buttons.add(add); buttons.add(update); buttons.add(delete); buttons.add(clear);
        c.gridx = 0; c.gridy = row + 1; c.gridwidth = 2;
        panel.add(buttons, c);
        return panel;
    }

    private void addField(JPanel p, GridBagConstraints c, int row, String label, JComponent field) {
        c.gridy = row; c.gridx = 0; c.gridwidth = 1; c.weightx = 0;
        p.add(new JLabel(label), c);
        c.gridx = 1; c.weightx = 1;
        p.add(field, c);
    }

    private JPanel buildTablePanel() {
        JPanel panel = new JPanel(new BorderLayout(8, 8));
        JPanel search = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JButton find = new JButton("Search");
        JButton showAll = new JButton("Show All");
        find.addActionListener(e -> refreshTable());
        showAll.addActionListener(e -> { searchField.setText(""); refreshTable(); });
        search.add(new JLabel("Search by roll/name/course:"));
        search.add(searchField);
        search.add(find);
        search.add(showAll);
        panel.add(search, BorderLayout.NORTH);
        table.setRowHeight(24);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        panel.add(new JScrollPane(table), BorderLayout.CENTER);
        return panel;
    }

    private Student readForm() {
        String roll = rollField.getText().trim();
        String name = nameField.getText().trim();
        String course = courseField.getText().trim();
        if (roll.isEmpty() || name.isEmpty() || course.isEmpty()) {
            throw new IllegalArgumentException("Roll Number, Name aur Course zaroori hain.");
        }
        String email = emailField.getText().trim();
        if (!email.isEmpty() && !email.matches("^[^@\\s]+@[^@\\s]+\\.[^@\\s]+$")) {
            throw new IllegalArgumentException("Valid email address enter karein.");
        }
        String phone = phoneField.getText().trim();
        if (!phone.isEmpty() && !phone.matches("[0-9+() -]{7,20}")) {
            throw new IllegalArgumentException("Valid phone number enter karein.");
        }
        return new Student(selectedId, roll, name, email, phone, course,
                (Integer) semesterBox.getSelectedItem(), (String) genderBox.getSelectedItem(),
                addressArea.getText().trim());
    }

    private void addStudent() {
        try {
            dao.insert(readForm());
            JOptionPane.showMessageDialog(this, "Student successfully add ho gaya.");
            clearForm(); refreshTable();
        } catch (IllegalArgumentException | SQLException ex) { showError(ex); }
    }

    private void updateStudent() {
        if (selectedId < 0) { showMessage("Update ke liye table se student select karein."); return; }
        try {
            dao.update(readForm());
            JOptionPane.showMessageDialog(this, "Student details update ho gayi.");
            clearForm(); refreshTable();
        } catch (IllegalArgumentException | SQLException ex) { showError(ex); }
    }

    private void deleteStudent() {
        if (selectedId < 0) { showMessage("Delete ke liye table se student select karein."); return; }
        int confirm = JOptionPane.showConfirmDialog(this, "Selected student delete karein?",
                "Confirm Delete", JOptionPane.YES_NO_OPTION);
        if (confirm != JOptionPane.YES_OPTION) return;
        try {
            dao.delete(selectedId);
            JOptionPane.showMessageDialog(this, "Student delete ho gaya.");
            clearForm(); refreshTable();
        } catch (SQLException ex) { showError(ex); }
    }

    private void refreshTable() {
        model.setRowCount(0);
        try {
            List<Student> students = dao.getAll(searchField.getText());
            for (Student s : students) {
                model.addRow(new Object[]{s.getId(), s.getRollNo(), s.getFullName(),
                        s.getEmail(), s.getPhone(), s.getCourse(), s.getSemester(),
                        s.getGender(), s.getAddress()});
            }
        } catch (SQLException ex) {
            showError(ex);
        }
    }

    private void loadSelected() {
        int row = table.getSelectedRow();
        selectedId = (int) model.getValueAt(row, 0);
        rollField.setText(value(row, 1));
        nameField.setText(value(row, 2));
        emailField.setText(value(row, 3));
        phoneField.setText(value(row, 4));
        courseField.setText(value(row, 5));
        semesterBox.setSelectedItem(Integer.parseInt(value(row, 6)));
        genderBox.setSelectedItem(value(row, 7));
        addressArea.setText(value(row, 8));
    }

    private String value(int row, int col) {
        Object v = model.getValueAt(row, col);
        return v == null ? "" : v.toString();
    }

    private void clearForm() {
        selectedId = -1;
        rollField.setText(""); nameField.setText(""); emailField.setText("");
        phoneField.setText(""); courseField.setText("");
        semesterBox.setSelectedIndex(0); genderBox.setSelectedIndex(0);
        addressArea.setText(""); table.clearSelection();
    }

    private void showError(Exception ex) {
        JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
    }

    private void showMessage(String message) {
        JOptionPane.showMessageDialog(this, message);
    }
}