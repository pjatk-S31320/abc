package com.example.animals.service;

import com.example.animals.dto.AnimalGetDto;
import com.example.animals.dto.AnimalPostDto;
import com.example.animals.dto.ExternalAnimalDto;
import com.example.animals.exception.BadGuessException;
import com.example.animals.feign.AnimalClient;
import com.example.animals.mapper.AnimalMapper;
import com.example.animals.model.Animal;
import com.example.animals.repository.AnimalRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.io.IOException;


@Service
@RequiredArgsConstructor
public class AnimalService {
    private final AnimalRepository animalRepository;
    private final AnimalClient animalClient;
    private final AnimalMapper animalMapper;
    private final UserService userService;

    public AnimalGetDto getById(Long id) {
        Animal animal = animalRepository.findById(id).orElseThrow(()-> new RuntimeException("Animal o id " + id + " nie istnieje"));
        AnimalGetDto animalGetDto = animalMapper.mapToAnimalGetDto(animal);
        return animalGetDto;
    }

    public AnimalGetDto getRandomAnimal() {
        ExternalAnimalDto externalAnimalDto = animalClient.getAnimalApiResponse()
                .getData()
                .get(0);
        Animal animal = animalMapper.mapToAnimal(externalAnimalDto);
        AnimalGetDto animalGetDto = animalMapper.mapToAnimalGetDto(animal);
        animalRepository.save(animal);
        return animalGetDto;
    }

    public ResponseEntity<?> getRandomAnimalPostDto(AnimalPostDto animalPostDto) throws IOException {
        Animal animal = animalRepository.findById(animalPostDto.id)
                .orElseThrow(() -> new BadGuessException(animalPostDto, userService));
        if (!animal.getBinomialName().equals(animalPostDto.binomialName)) {
            throw new BadGuessException(animalPostDto, userService);
        }
        userService.Complete(animalPostDto);
        if (userService.getStreak() == 10) {

            return userService.generateCertificate();

        }
        if (userService.getPoints() == 10) {
            return ResponseEntity.ok(userService.getLists());

        }
        return ResponseEntity.ok("dobra odpowiedz");
    }
}
