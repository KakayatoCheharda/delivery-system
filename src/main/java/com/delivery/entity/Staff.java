package com.delivery.entity;

import javax.persistence.*;

@Entity
@Table(name = "staff")
public class Staff {
    @Id
    @Column(name = "phone", length = 15)
    private String phone;

    @Column(name = "last_name", nullable = false)
    private String lastName;

    @Column(name = "first_name", nullable = false)
    private String firstName;

    @Column(name = "patronymic")
    private String patronymic;

    @Column(name = "email", nullable = false, unique = true)
    private String email;

    @Column(name = "role_title")
    private String roleTitle;

    @Column(name = "is_active")
    private Boolean isActive;

    @Column(name = "ogc_phone")
    private String ogcPhone;

    public Staff(String phone, String lastName, String firstName, String patronymic, String email, String roleTitle, Boolean isActive, String ogcPhone) {
        this.phone = phone;
        this.lastName = lastName;
        this.firstName = firstName;
        this.patronymic = patronymic;
        this.email = email;
        this.roleTitle = roleTitle;
        this.isActive = isActive;
        this.ogcPhone = ogcPhone;
    }

    public Staff() {

    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getPatronymic() {
        return patronymic;
    }

    public void setPatronymic(String patronymic) {
        this.patronymic = patronymic;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getRoleTitle() {
        return roleTitle;
    }

    public void setRoleTitle(String roleTitle) {
        this.roleTitle = roleTitle;
    }

    public String getOgcPhone() {
        return ogcPhone;
    }

    public void setOgcPhone(String ogcPhone) {
        this.ogcPhone = ogcPhone;
    }

    public Boolean getActive() {
        return isActive;
    }

    public void setIsActive(Boolean active) {
        isActive = active;
    }
}