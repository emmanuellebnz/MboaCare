package com.Stock.Stockini.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;

import java.time.LocalDate;
@Entity
@Table(name = "customers")
public class Customer {
    @Id @GeneratedValue(strategy = GenerationType.UUID)
    private String idCustomer;
//    @NotEmpty(message = "Fill this field")
    private String firstName;
//    @NotEmpty(message = "Fill this field")
    private String lastName;
//    @Email(message = "Incorrect email format")
//    @NotEmpty(message = "Fill this field")
    private String email;
//    @Column(name = "tel", nullable = false, unique = true)
    private String phone;
    private Boolean status;
    //@Temporal(TemporalType.TIME)
    private LocalDate createdAt;
    //@Temporal(TemporalType.TIME)
    private LocalDate updatedAt;
    @OneToOne
    private Location location;

    public Customer() {}

    public Customer(String firstName, String lastName, String email, String phone, Location location) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.phone = phone;
    }

    public Customer(String idCustomer, String firstName, String lastName, String email, String phone, Boolean status, LocalDate createdAt, LocalDate updatedAt, Location location) {
        this.idCustomer = idCustomer;
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.phone = phone;
        this.status = status;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
        this.location = location;
    }

    public Customer(String idCustomer, String firstName, String lastName, String email, String phone) {
        this.idCustomer = idCustomer;
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.phone = phone;
    }

    public Customer(String firstName, String lastName, String phone, String email) {
    }

    public String getIdCustomer() {
        return idCustomer;
    }

    public void setIdCustomer(String idCustomer) {
        this.idCustomer = idCustomer;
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

    public Boolean getStatus() {
        return status;
    }

    public void setStatus(Boolean status) {
        this.status = status;
    }

    public LocalDate getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDate createdAt) {
        this.createdAt = createdAt;
    }

    public LocalDate getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(LocalDate updatedAt) {
        this.updatedAt = updatedAt;

    }

    public Location getLocation() {
        return location;
    }

    public void setLocation(Location location) {
        this.location = location;
    }
}
