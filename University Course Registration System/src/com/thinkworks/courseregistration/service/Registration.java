package com.thinkworks.courseregistration.service;

import com.thinkworks.courseregistration.dto.Course;
import com.thinkworks.courseregistration.dto.Student;



public class Registration {

    public void printCourseDetails(Course course) {
        System.out.println("Course Capacity: " + course.getCapacity());
        System.out.println( "Duration: " + course.getNumberOfYears() + " years");
        System.out.println("Credits: " + course.getCreditsForSelectedCourse());
    }

    public void printStudentDetails(Student student) {
        System.out.println("Student: " + student.getStudentName());
        System.out.println("Phone number: " + student.getPhoneNumber());
        System.out.println("Age: " + student.getStudentAge());
        System.out.println("Email: " + student.getEmail());
    }

    public void printRegistrationDetails(Student student) {
        System.out.println("Courses enrolled by " + student.getStudentName() + ":");
        for (Course course : student.getCourses()) {
            System.out.println("Credits: " + course.getCreditsForSelectedCourse() + ", Duration: " + course.getNumberOfYears() + " years");
        }
        System.out.println("Total Credits: " + student.calculateTotalCredits(student.getCourses()));
    }

    public void printLowCapacityCourses(Course[] courses) {
        System.out.println("Low Capacity Courses:");
        for (Course course : courses) {
            if (course.getCapacity() <= 2) {
                System.out.println("Capacity: " + course.getCapacity() + ", Credits: " + course.getCreditsForSelectedCourse());
            }
        }
    }

}
