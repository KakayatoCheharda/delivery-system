package com.delivery.entity;

import javax.persistence.*;

@Entity
@Table(name = "director")
public class Director {
    @Id
    @Column(name = "phone", length = 15)
    private String phone;

    @Column(name = "last_name")
    private String lastName;

    @Column(name = "first_name")
    private String firstName;

    @Column(name = "patronymic")
    private String patronymic;

    @Column(name = "email")
    private String email;

    @Column(name = "salary")
    private Integer salary;

    public String getPhone() { return phone; }

    public void setPhone(String phone) { this.phone = phone; }

    public String getLastName() { return lastName; }

    public void setLastName(String lastName) { this.lastName = lastName; }

    public String getFirstName() { return firstName; }

    public void setFirstName(String firstName) { this.firstName = firstName; }

    public String getPatronymic() { return patronymic; }

    public void setPatronymic(String patronymic) { this.patronymic = patronymic; }

    public String getEmail() { return email; }

    public void setEmail(String email) { this.email = email; }

    public Integer getSalary() { return salary; }

    public void setSalary(Integer salary) { this.salary = salary; }
}