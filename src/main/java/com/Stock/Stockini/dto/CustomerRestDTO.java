package com.Stock.Stockini.dto;

public class CustomerRestDTO {
    private String idCustomer;
    private String firstName;
    private String lastName;
    private String email;
    private String phone;

    public CustomerRestDTO() {
    }

    public CustomerRestDTO(String idCustomer, String firstName, String lastName, String email, String phone) {
        this.idCustomer = idCustomer;
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.phone = phone;
    }

    public CustomerRestDTO(String idCustomer, String firstName, String lastName, String email, String phone, String town, Integer postalCode) {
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
}
