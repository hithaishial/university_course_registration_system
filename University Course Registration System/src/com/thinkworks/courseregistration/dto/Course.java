package com.thinkworks.courseregistration.dto;

public class Course {

    private int capacity;
    private int numberOfYears;
    private int creditsForSelectedCourse;


    public Course(int capacity, int numberOfYears, int creditsForSelectedCourse) {
        this.capacity = capacity;
        this.numberOfYears = numberOfYears;
        this.creditsForSelectedCourse = creditsForSelectedCourse;
    }

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    public int getNumberOfYears() {
        return numberOfYears;
    }

    public void setNumberOfYears(int numberOfYears) {
        this.numberOfYears = numberOfYears;
    }

    public int getCreditsForSelectedCourse() {
        return creditsForSelectedCourse;
    }

    public void setCreditsForSelectedCourse(int creditsForSelectedCourse) {
        this.creditsForSelectedCourse = creditsForSelectedCourse;
    }


}
