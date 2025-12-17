package com.example.animals.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data

public class Animal {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String binomialName;
    private String commonName;
    private String location;
    private String wikiLink;
    private String lastRecord;
    private String imageSrc;
    @Lob
    private String shortDesc;

}
