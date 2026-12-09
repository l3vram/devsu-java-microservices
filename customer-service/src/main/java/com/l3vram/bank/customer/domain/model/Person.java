package com.l3vram.bank.customer.domain.model;

import com.l3vram.bank.customer.domain.exception.DomainValidationException;

public abstract class Person {

    private final Long id;
    private String name;
    private Gender gender;
    private Integer age;
    private String identification;
    private String address;
    private String phone;

    protected Person(Long id, String name, Gender gender, Integer age, String identification, String address, String phone) {
        this.id = id;
        applyPersonalData(name, gender, age, identification, address, phone);
    }

    protected final void applyPersonalData(String name, Gender gender, Integer age, String identification, String address, String phone) {
        if (age != null && age <= 0) {
            throw new DomainValidationException("La edad debe ser mayor a 0");
        }
        this.name = requireText(name, "nombre");
        this.identification = requireText(identification, "identificación");
        this.gender = gender;
        this.age = age;
        this.address = address;
        this.phone = phone;
    }

    protected static String requireText(String value, String field) {
        if (value == null || value.isBlank()) {
            throw new DomainValidationException("El campo " + field + " es obligatorio");
        }
        return value.trim();
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public Gender getGender() {
        return gender;
    }

    public Integer getAge() {
        return age;
    }

    public String getIdentification() {
        return identification;
    }

    public String getAddress() {
        return address;
    }

    public String getPhone() {
        return phone;
    }
}