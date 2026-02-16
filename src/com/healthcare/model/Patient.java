package com.healthcare.model;

import java.util.UUID;

public class Patient {

    private String patientId;
    private String name;
    private int age;
    private String gender;
    private String phoneNumber;
    private String email;

    public Patient(String name, int age, String gender, String phoneNumber, String email) {
        this.patientId = UUID.randomUUID().toString();
        this.name = name;
        this.age = age;
        this.gender = gender;
        this.phoneNumber = phoneNumber;
        this.email = email;
    }

    public String getPatientId() {
        return patientId;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public String getGender() {
        return gender;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public String getEmail() {
        return email;
    }

    @Override
    public String toString() {
        return "Patient{" +
                "id='" + patientId + '\'' +
                ", name='" + name + '\'' +
                ", age=" + age +
                ", gender='" + gender + '\'' +
                '}';
    }
}
