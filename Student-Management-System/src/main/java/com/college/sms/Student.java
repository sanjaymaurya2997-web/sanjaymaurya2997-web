package com.college.sms;

public class Student {
    private int id;
    private String rollNo, fullName, email, phone, course, gender, address;
    private int semester;

    public Student(int id, String rollNo, String fullName, String email, String phone,
                   String course, int semester, String gender, String address) {
        this.id = id;
        this.rollNo = rollNo;
        this.fullName = fullName;
        this.email = email;
        this.phone = phone;
        this.course = course;
        this.semester = semester;
        this.gender = gender;
        this.address = address;
    }

    public int getId() { return id; }
    public String getRollNo() { return rollNo; }
    public String getFullName() { return fullName; }
    public String getEmail() { return email; }
    public String getPhone() { return phone; }
    public String getCourse() { return course; }
    public int getSemester() { return semester; }
    public String getGender() { return gender; }
    public String getAddress() { return address; }
}