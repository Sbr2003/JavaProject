// src/main/java/com/spring/studentregistration/entity/Student.java
package com.spring.studentregistration.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "student_registration_form")
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @Column(nullable=false)
    private String contact;

    @Column(nullable=false)
    private String email;

    @Column(nullable=false)
    private String name;

    private String address;

    @Column(nullable=false)
    private String gender;

    @Column(nullable=false)
    private String caste;
    @Column(nullable=false)
    private int marks;

    @Column(nullable=false)
    private String preference;

    @Column(length=100)
    private String description;

    public Student() {
    	super();
    }

    public Student(long id, String contact, String email, String name, String address,
                   String gender, String caste, int marks, String preference, String description) {
        this.id = id;
        this.contact = contact;
        this.email = email;
        this.name = name;
        this.address = address;
        this.gender = gender;
        this.caste = caste;
        this.marks = marks;
        this.preference = preference;
        this.description = description;
    }

    // Getters & Setters

    public long getId() { return id; }
    public void setId(long id) { this.id = id; }

    public String getContact() { return contact; }
    public void setContact(String contact) { this.contact = contact; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }

    public String getGender() { return gender; }
    public void setGender(String gender) { this.gender = gender; }

    public String getCaste() { return caste; }
    public void setCaste(String caste) { this.caste = caste; }

    public int getMarks() { return marks; }
    public void setMarks(int marks) { this.marks = marks; }

    public String getPreference() { return preference; }
    public void setPreference(String preference) { this.preference = preference; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    @Override
    public String toString() {
        return "Student{" +
                "id=" + id +
                ", contact='" + contact + '\'' +
                ", email='" + email + '\'' +
                ", name='" + name + '\'' +
                ", address='" + address + '\'' +
                ", gender='" + gender + '\'' +
                ", caste='" + caste + '\'' +
                ", marks=" + marks +
                ", preference='" + preference + '\'' +
                ", description='" + description + '\'' +
                '}';
    }
}
