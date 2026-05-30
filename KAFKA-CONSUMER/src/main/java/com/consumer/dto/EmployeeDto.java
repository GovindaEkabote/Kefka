package com.consumer.dto;

public class EmployeeDto {

    private Long id;
    private String name;
    private String email;
    private String company;

    private  Address address;

    public EmployeeDto(Long id, String name, String email, String company, Address address) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.company = company;
        this.address = address;
    }

    public EmployeeDto() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getCompany() {
        return company;
    }

    public void setCompany(String company) {
        this.company = company;
    }

    public Address getAddress() {
        return address;
    }

    public void setAddress(Address address) {
        this.address = address;
    }

    @Override
    public String toString() {
        return "EmployeeDto{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", email='" + email + '\'' +
                ", company='" + company + '\'' +
                ", address=" + address +
                '}';
    }
}
