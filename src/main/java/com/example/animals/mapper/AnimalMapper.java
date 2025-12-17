package com.example.animals.mapper;

import com.example.animals.dto.AnimalGetDto;
import com.example.animals.dto.ExternalAnimalDto;
import com.example.animals.model.Animal;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface AnimalMapper {
    Animal mapToAnimal(ExternalAnimalDto ExternalAnimalDto);

    AnimalGetDto mapToAnimalGetDto(Animal animal);

}
