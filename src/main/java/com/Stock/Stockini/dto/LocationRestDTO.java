package com.Stock.Stockini.dto;

public class LocationRestDTO {
    private String town;
    private Integer postalCode;

    public LocationRestDTO() {
    }

    public LocationRestDTO(String town, Integer postalCode) {
        this.town = town;
        this.postalCode = postalCode;
    }

    public LocationRestDTO(String locationId, String town, String street) {
    }

    public String getTown() {
        return town;
    }

    public void setTown(String town) {
        this.town = town;
    }

    public Integer getPostalCode() {
        return postalCode;
    }

    public void setPostalCode(Integer postalCode) {
        this.postalCode = postalCode;
    }
}
