package com.manage_students.model;

public class Student {

    private int    id;
    private String firstName;
    private String lastName;
    private String email;
    private int    age;

    // Constructor (without id — for INSERT)
    public Student(String firstName, String lastName, String email, int age) {
        this.firstName = firstName;
        this.lastName  = lastName;
        this.email     = email;
        this.age       = age;
    }

    // Constructor (with id — for UPDATE / display)
    public Student(int id, String firstName, String lastName, String email, int age) {
        this.id        = id;
        this.firstName = firstName;
        this.lastName  = lastName;
        this.email     = email;
        this.age       = age;
    }

    // Getters & Setters
    public int    getId()        { return id; }
    public void   setId(int id)  { this.id = id; }

    public String getFirstName()             { return firstName; }
    public void   setFirstName(String fn)    { this.firstName = fn; }

    public String getLastName()              { return lastName; }
    public void   setLastName(String ln)     { this.lastName = ln; }

    public String getEmail()                 { return email; }
    public void   setEmail(String email)     { this.email = email; }

    public int    getAge()                   { return age; }
    public void   setAge(int age)            { this.age = age; }
}