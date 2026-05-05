package com.ecommerce.petstore.controller;

import com.ecommerce.petstore.DTO.PetDto;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class PetController {
    @GetMapping("/pet/add")
    public String getPetAddFrom(Model model) {
        model.addAttribute("petDto", new PetDto());
        return "pet/add-from";
    }

    @PostMapping("/pet/add")
    public String postNewPet(@Valid @ModelAttribute("petDto") PetDto petDto,
                             BindingResult result,
                             Model model) {
        if(result.hasErrors()) {
            return "pet/add-from";
        }
        model.addAttribute("addSuccess", "Add new pet successfully!");
        return "pet/add-success";
    }
}
