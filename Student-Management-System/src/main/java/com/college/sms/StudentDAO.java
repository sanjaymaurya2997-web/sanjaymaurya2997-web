package com.college.sms;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class StudentDAO {
    private static final String COLUMNS =
            "id, roll_no, full_name, email, phone, course, semester, gender, address";

    public List<Student> getAll(String keyword) throws SQLException {
        String sql = "SELECT " + COLUMNS + " FROM students " +
                "WHERE roll_no LIKE ? OR full_name LIKE ? OR course LIKE ? ORDER BY id DESC";
        List<Student> students = new ArrayList<>();
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            String q = "%" + keyword.trim() + "%";
            ps.setString(1, q);
            ps.setString(2, q);
            ps.setString(3, q);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) students.add(map(rs));
            }
        }
        return students;
    }

    public void insert(Student s) throws SQLException {
        String sql = "INSERT INTO students (roll_no, full_name, email, phone, course, semester, gender, address) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            bind(ps, s);
            ps.executeUpdate();
        }
    }

    public void update(Student s) throws SQLException {
        String sql = "UPDATE students SET roll_no=?, full_name=?, email=?, phone=?, course=?, semester=?, gender=?, address=? WHERE id=?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            bind(ps, s);
            ps.setInt(9, s.getId());
            if (ps.executeUpdate() == 0) throw new SQLException("Student record nahi mila.");
        }
    }

    public void delete(int id) throws SQLException {
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement("DELETE FROM students WHERE id=?")) {
            ps.setInt(1, id);
            if (ps.executeUpdate() == 0) throw new SQLException("Student record nahi mila.");
        }
    }

    private void bind(PreparedStatement ps, Student s) throws SQLException {
        ps.setString(1, s.getRollNo());
        ps.setString(2, s.getFullName());
        ps.setString(3, s.getEmail());
        ps.setString(4, s.getPhone());
        ps.setString(5, s.getCourse());
        ps.setInt(6, s.getSemester());
        ps.setString(7, s.getGender());
        ps.setString(8, s.getAddress());
    }

    private Student map(ResultSet rs) throws SQLException {
        return new Student(rs.getInt("id"), rs.getString("roll_no"),
                rs.getString("full_name"), rs.getString("email"),
                rs.getString("phone"), rs.getString("course"),
                rs.getInt("semester"), rs.getString("gender"),
                rs.getString("address"));
    }
}