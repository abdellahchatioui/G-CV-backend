package com.cvgenerator.model;

import java.time.LocalDate;

import lombok.*;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class Formation {
    private String diplome;
    private String etablissement;
    private String lieu;
    private LocalDate dateObtention;
    private String mention;

}
