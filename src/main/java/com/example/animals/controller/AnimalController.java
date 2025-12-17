package com.example.animals.controller;

import com.example.animals.dto.AnimalGetDto;
import com.example.animals.dto.AnimalPostDto;
import com.example.animals.service.AnimalService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;

@RestController
@RequiredArgsConstructor
@RequestMapping("/animal")
public class AnimalController {
    private final AnimalService animalService;

    @GetMapping
    public AnimalGetDto getAnimal() {
        return animalService.getRandomAnimal();

    }
    @GetMapping("/{id}")
    public AnimalGetDto getAnimalById(@PathVariable Long id) {
        return animalService.getById(id);
    }

    @PostMapping
    public ResponseEntity<?> postAnimal(@RequestBody AnimalPostDto animalPostDto) throws IOException {
        return animalService.getRandomAnimalPostDto(animalPostDto);
    }

}

