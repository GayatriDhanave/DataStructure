package com.entity;

public class Contact {
    private String name;
    private Long contactNum;

    public Contact (String name, Long contactNum) {
        this.name = name;
        this.contactNum = contactNum;
    }

    @Override
    public String toString () {
        return "Contact{" +
                "name='" + name + '\'' +
                ", contactNum=" + contactNum +
                '}';
    }

    public String getName () {
        return name;
    }

    public void setName (String name) {
        this.name = name;
    }

    public Long getContactNum () {
        return contactNum;
    }

    public void setContactNum (Long contactNum) {
        this.contactNum = contactNum;
    }
}
