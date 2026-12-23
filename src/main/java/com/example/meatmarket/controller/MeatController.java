package com.example.meatmarket.controller;

import com.example.meatmarket.entity.Meat;
import com.example.meatmarket.service.MeatService;
import com.example.meatmarket.dto.CreateMeatRequest;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

@RestController
@RequestMapping("/meats")
public class MeatController {

    private final MeatService meatService;

    public MeatController(MeatService meatService) {
        this.meatService = meatService;
    }

    @GetMapping
    public List<Meat> getAllMeats() {
        return meatService.getAllMeats();
    }

    @PostMapping
    public Meat createMeat(@Valid @RequestBody CreateMeatRequest request) {
        return meatService.createMeat(request);
    }
}