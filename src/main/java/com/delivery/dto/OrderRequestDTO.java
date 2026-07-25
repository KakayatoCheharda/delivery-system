package com.delivery.dto;

import java.util.List;

public class OrderRequestDTO {
    private Integer addressClientCode;
    private String comment;
    private Boolean leaveByDoor;
    private List<OrderItemDTO> items;

    public Integer getAddressClientCode() { return addressClientCode; }

    public void setAddressClientCode(Integer addressClientCode) { this.addressClientCode = addressClientCode; }

    public String getComment() { return comment; }

    public void setComment(String comment) { this.comment = comment; }

    public Boolean getLeaveByDoor() { return leaveByDoor; }

    public void setLeaveByDoor(Boolean leaveByDoor) { this.leaveByDoor = leaveByDoor; }

    public List<OrderItemDTO> getItems() { return items; }

    public void setItems(List<OrderItemDTO> items) { this.items = items; }
}