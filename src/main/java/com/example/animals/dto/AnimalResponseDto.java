package com.example.animals.dto;

import lombok.Data;

import java.util.List;

@Data
public class AnimalResponseDto {
    public String status;
    public List<ExternalAnimalDto> data;
}
