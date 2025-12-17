package com.example.animals.exception;

import com.example.animals.dto.AnimalPostDto;
import com.example.animals.service.UserService;

public class BadGuessException extends RuntimeException {
    public BadGuessException(AnimalPostDto animalPostDto, UserService userService) {
        super("zle");
        userService.unComplete(animalPostDto);
    }

}
