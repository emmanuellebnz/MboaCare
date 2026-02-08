package com.Stock.Stockini.dto;

import jakarta.persistence.Column;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;

public class CustomerRequestDto {
    @NotEmpty(message = "Fill this field")
    private String firstName;
    @NotEmpty(message = "Fill this field")
    private String lastName;
    @Email(message = "Incorrect email format")
    @NotEmpty(message = "Fill this field")
    private String email;
    @Column(name = "tel", nullable = false, unique = true)
    private String phone;
    private LocationReqDTO location;

    public CustomerRequestDto(LocationReqDTO location) {
        this.location = location;
    }

    public CustomerRequestDto() {
    }

    public CustomerRequestDto(String firstName, String lastName, String email, String phone) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.phone = phone;
    }

    public CustomerRequestDto(String idCustomer, String lastName, String lastName1, String email, String phone) {
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public LocationReqDTO getLocation() {
        return location;
    }

    public void setLocation(LocationReqDTO location) {
        this.location = location;
    }
}
