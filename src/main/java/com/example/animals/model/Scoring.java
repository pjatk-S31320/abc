package com.example.animals.model;

import lombok.Data;

import java.util.HashSet;
import java.util.Set;


@Data
public class Scoring {

    private int streak = 0;
    private Set<String> goodGuesses = new HashSet<>();
    private Set<String> badGuesses = new HashSet<>();
}
