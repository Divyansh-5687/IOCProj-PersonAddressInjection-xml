package com.nt.person;

import com.nt.address.Address;

public class Person {
    private String name;
    private Address address;

    // Setter methods
    public void setName(String name) {
        this.name = name;
    }

    public void setAddress(Address address) {
        this.address = address;
    }

    // Method to display info
    public void displayInfo() {
        System.out.println("Name: " + name);
        System.out.println("City: " + address.getCity());
        System.out.println("Country: " + address.getCountry());
    }
}