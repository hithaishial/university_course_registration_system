package com.thinkworks.courseregistration.runner;

import com.thinkworks.courseregistration.dto.Course;
import com.thinkworks.courseregistration.dto.CourseTypes;
import com.thinkworks.courseregistration.dto.Student;
import com.thinkworks.courseregistration.service.Registration;

public class MainRunner {

    public static void main(String[] args) {

        Course c = new Course(12, 3, 20);
        Course c1 = new Course(2, 2, 18);
        Course c2 = new Course(15, 4, 30);
        Course c3 = new Course(1, 3, 12);

        Course[] courses = {c, c1, c2, c3};

        Student s = new Student("Hithaishi", "9384923879", 21, "hitha@gmail.com", CourseTypes.POSTGRADUATE, courses);
        Student s1 = new Student("Yogitha", "394859873", 26, "yogitha@gmail.com", CourseTypes.PHD, courses);

        Registration r = new Registration();

        System.out.println("Showing course details: ");
        r.printCourseDetails(c);
        System.out.println(" ");
        r.printCourseDetails(c1);
        System.out.println(" ");
        r.printCourseDetails(c3);
        System.out.println(" ");
        System.out.println(" ");

        System.out.println("Showing student details: ");
        r.printStudentDetails(s);
        System.out.println(" ");
        r.printStudentDetails(s1);

        System.out.println(" ");
        System.out.println(" ");

        System.out.println(" ");
        System.out.println(" ");

        System.out.println("Showing registration details: ");
        r.printRegistrationDetails(s);
        System.out.println(" ");
        r.printRegistrationDetails(s1);

        System.out.println(" ");
        System.out.println(" ");

        System.out.println("Showing low capacity courses: ");
        r.printLowCapacityCourses(s.getCourses());
    }
}
