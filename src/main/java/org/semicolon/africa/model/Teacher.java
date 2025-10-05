package main.java.org.semicolon.africa.model;

import main.java.org.semicolon.africa.interfacePackage.SchoolInterface;

public class Teacher implements SchoolInterface {
    private String name;
    private String age;
    private String gender;
    private String address;
    private String phoneNumber;
    private String email;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAge() {
        return age;
    }

    public void setAge(String age) {
        this.age = age;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    @Override
    public String register(String name, String age, String gender, String address, String phoneNumber, String email) {
        return "";
    }

    @Override
    public String login(String email, String password) {
        return "";
    }
}
