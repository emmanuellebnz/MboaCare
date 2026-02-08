package com.Stock.Stockini.entity;

import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
@Table(name = "locations")
public class Location {
    @Id
    private String locationId;
    private String town;
    private String postalCode;
    private String street;
    //@Temporal(TemporalType.TIME)
    private LocalDate createdAt;
    //@Temporal(TemporalType.TIME)
    private LocalDate updatedAt;
    private Boolean status;

    public Location() {}

    public Location(String locationId, String town, String postalCode, String street, LocalDate createdAt, LocalDate updatedAt, Boolean status) {
        this.locationId = locationId;
        this.town = town;
        this.postalCode = postalCode;
        this.street = street;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
        this.status = status;
    }

    public Location(String town, String postalCode) {
        this.town = town;
        this.postalCode = postalCode;
    }

    public Location(String town, Integer postalCode) {
    }

    public String getLocationId() {
        return locationId;
    }

    public void setLocationId(String locationId) {
        this.locationId = locationId;
    }

    public String getTown() {
        return town;
    }

    public void setTown(String town) {
        this.town = town;
    }

    public String getPostalCode() {
        return postalCode;
    }

    public void setPostalCode(String postalCode) {
        this.postalCode = postalCode;
    }

    public String getStreet() {
        return street;
    }

    public void setStreet(String street) {
        this.street = street;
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

    public Boolean getStatus() {
        return status;
    }

    public void setStatus(Boolean status) {
        this.status = status;
    }
}
