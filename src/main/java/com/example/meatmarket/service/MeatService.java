package com.example.meatmarket.service;

import com.example.meatmarket.dto.CreateMeatRequest;
import com.example.meatmarket.dto.MeatResponse;
import com.example.meatmarket.entity.Meat;
import com.example.meatmarket.repository.MeatRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MeatService {

    private final MeatRepository meatRepository;

    public MeatService(MeatRepository meatRepository) {
        this.meatRepository = meatRepository;
    }

    public List<Meat> getAllMeats() {
        return meatRepository.findAll();
    }

    public Meat createMeat(CreateMeatRequest request) {

        Meat meat = new Meat(
                request.getName(),
                request.getPrice(),
                request.getStock()
        );

        return meatRepository.save(meat);
    }

    public MeatResponse toResponse(Meat meat) {
        return new MeatResponse(
                meat.getId(),
                meat.getName(),
                meat.getPrice(),
                meat.getStock()
        );
    }
}