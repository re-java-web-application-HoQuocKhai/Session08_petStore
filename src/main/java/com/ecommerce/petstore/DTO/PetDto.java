package com.ecommerce.petstore.DTO;

import com.ecommerce.petstore.annotation.PetCode;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class PetDto {
    @NotBlank(message = "Tên thú cưng bắt buộc phải điền.")
    @Size(min = 2, max = 30, message = "Tên thú cưng phải từ 2 đến 30 ký tự")
    private String petName;

    @Min(value = 0, message = "Tuổi bắt buộc từ 0 trở lên.")
    private int age;

    @NotBlank(message = "Pet code không được để trống")
    @PetCode
    private String petCode;

    public PetDto(String petName, int age, String petCode) {
        this.petName = petName;
        this.age = age;
        this.petCode = petCode;
    }

    public PetDto() {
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
