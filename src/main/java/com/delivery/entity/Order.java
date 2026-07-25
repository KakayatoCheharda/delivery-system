package com.delivery.entity;

import javax.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "orders")
public class Order {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "code")
    private Integer code;

    @Column(name = "client_phone")
    private String clientPhone;

    @Column(name = "address_client_code")
    private Integer addressClientCode;

    @Column(name = "registration_time")
    private LocalDateTime registrationTime;

    @Column(name = "comment")
    private String comment;

    @Column(name = "leave_by_door")
    private Boolean leaveByDoor;

    @Column(name = "picking_code")
    private Integer pickingCode;

    @Column(name = "delivery_code")
    private Integer deliveryCode;

    @Column(name = "picking_start_time")
    private LocalDateTime pickingStartTime;

    @Column(name = "picking_end_time")
    private LocalDateTime pickingEndTime;

    @Column(name = "delivery_start_time")
    private LocalDateTime deliveryStartTime;

    @Column(name = "delivery_end_time")
    private LocalDateTime deliveryEndTime;

    @Column(name = "status_title")
    private String statusTitle;

    @Column(name = "complaint_time")
    private LocalDateTime complaintTime;

    @Column(name = "complaint_comment")
    private String complaintComment;

    @Column(name = "complaint_status_title")
    private String complaintStatusTitle;

    public Integer getCode() {
        return code;
    }

    public void setCode(Integer code) {
        this.code = code;
    }

    public String getClientPhone() {
        return clientPhone;
    }

    public void setClientPhone(String clientPhone) {
        this.clientPhone = clientPhone;
    }

    public Integer getAddressClientCode() {
        return addressClientCode;
    }

    public void setAddressClientCode(Integer addressClientCode) {
        this.addressClientCode = addressClientCode;
    }

    public LocalDateTime getRegistrationTime() {
        return registrationTime;
    }

    public void setRegistrationTime(LocalDateTime registrationTime) {
        this.registrationTime = registrationTime;
    }

    public String getComment() {
        return comment;
    }

    public void setComment(String comment) {
        this.comment = comment;
    }

    public Boolean getLeaveByDoor() {
        return leaveByDoor;
    }

    public void setLeaveByDoor(Boolean leaveByDoor) {
        this.leaveByDoor = leaveByDoor;
    }

    public Integer getPickingCode() {
        return pickingCode;
    }

    public void setPickingCode(Integer pickingCode) {
        this.pickingCode = pickingCode;
    }

    public Integer getDeliveryCode() {
        return deliveryCode;
    }

    public void setDeliveryCode(Integer deliveryCode) {
        this.deliveryCode = deliveryCode;
    }

    public LocalDateTime getPickingStartTime() {
        return pickingStartTime;
    }

    public void setPickingStartTime(LocalDateTime pickingStartTime) {
        this.pickingStartTime = pickingStartTime;
    }

    public LocalDateTime getPickingEndTime() {
        return pickingEndTime;
    }

    public void setPickingEndTime(LocalDateTime pickingEndTime) {
        this.pickingEndTime = pickingEndTime;
    }

    public LocalDateTime getDeliveryStartTime() {
        return deliveryStartTime;
    }

    public void setDeliveryStartTime(LocalDateTime deliveryStartTime) {
        this.deliveryStartTime = deliveryStartTime;
    }

    public LocalDateTime getDeliveryEndTime() {
        return deliveryEndTime;
    }

    public void setDeliveryEndTime(LocalDateTime deliveryEndTime) {
        this.deliveryEndTime = deliveryEndTime;
    }

    public String getStatusTitle() {
        return statusTitle;
    }

    public void setStatusTitle(String statusTitle) {
        this.statusTitle = statusTitle;
    }

    public LocalDateTime getComplaintTime() {
        return complaintTime;
    }

    public void setComplaintTime(LocalDateTime complaintTime) {
        this.complaintTime = complaintTime;
    }

    public String getComplaintComment() {
        return complaintComment;
    }

    public void setComplaintComment(String complaintComment) {
        this.complaintComment = complaintComment;
    }

    public String getComplaintStatusTitle() {
        return complaintStatusTitle;
    }

    public void setComplaintStatusTitle(String complaintStatusTitle) {
        this.complaintStatusTitle = complaintStatusTitle;
    }
}