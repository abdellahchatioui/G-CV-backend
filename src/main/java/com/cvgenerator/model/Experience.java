package com.cvgenerator.model;

import java.time.LocalDate;
import lombok.*;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class Experience {
    private String poste;
    private String entreprise;
    private String lieu;
    private LocalDate dateDebut;
    private LocalDate dateFin;
    private boolean enCours;
    private String description;
    
}
