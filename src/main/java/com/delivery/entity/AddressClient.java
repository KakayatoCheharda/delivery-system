package com.delivery.entity;

import javax.persistence.*;

@Entity
@Table(name = "address_client")
public class AddressClient {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "code")
    private Integer code;

    @Column(name = "client_phone")
    private String clientPhone;

    @Column(name = "street")
    private String street;

    @Column(name = "building")
    private String building;

    @Column(name = "apartment")
    private String apartment;

    @Column(name = "intercom_code")
    private String intercomCode;

    public Integer getCode() { return code; }

    public void setCode(Integer code) { this.code = code; }

    public String getClientPhone() { return clientPhone; }

    public void setClientPhone(String clientPhone) { this.clientPhone = clientPhone; }

    public String getStreet() { return street; }

    public void setStreet(String street) { this.street = street; }

    public String getBuilding() { return building; }

    public void setBuilding(String building) { this.building = building; }

    public String getApartment() { return apartment; }

    public void setApartment(String apartment) { this.apartment = apartment; }

    public String getIntercomCode() { return intercomCode; }

    public void setIntercomCode(String intercomCode) { this.intercomCode = intercomCode; }
}