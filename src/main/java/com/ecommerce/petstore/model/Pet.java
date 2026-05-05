package com.ecommerce.petstore.model;

public class Pet {
    private String petName;
    private int age;
    private String petCode;

    public Pet(String petName, int age, String petCode) {
        this.petName = petName;
        this.age = age;
        this.petCode = petCode;
    }

    public String getPetName() {
        return petName;
    }

    public void setPetName(String petName) {
        this.petName = petName;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getPetCode() {
        return petCode;
    }

    public void setPetCode(String petCode) {
        this.petCode = petCode;
    }
}
