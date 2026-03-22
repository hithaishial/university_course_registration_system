package com.thinkworks.courseregistration.dto;

public class Student {

    private String studentName;
    private String phoneNumber;
    private int studentAge;
    private String email;
    private CourseTypes courseTypes;
    private Course[] courses;

    public Student(String studentName, String phoneNumber, int studentAge, String email, CourseTypes courseTypes, Course[] courses) {
        this.studentName = studentName;
        this.phoneNumber = phoneNumber;
        this.studentAge = studentAge;
        this.email = email;
        this.courseTypes = courseTypes;
        this.courses = courses;
    }

    public String getStudentName() {
        return studentName;
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public int getStudentAge() {
        return studentAge;
    }

    public void setStudentAge(int studentAge) {
        this.studentAge = studentAge;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public CourseTypes getCourseTypes() {
        return courseTypes;
    }

    public void setCourseTypes(CourseTypes courseTypes) {
        this.courseTypes = courseTypes;
    }

    public Course[] getCourses() {
        return courses;
    }

    public void setCourses(Course[] courses) {
        this.courses = courses;
    }

    public double calculateTotalCredits(Course[] courses){

        double totalCredits = 0;
        if (courses != null){

            for (Course course: courses){

                totalCredits = totalCredits + (course.getCreditsForSelectedCourse() *course.getNumberOfYears());
            }
        }
        return totalCredits;
    }
}
