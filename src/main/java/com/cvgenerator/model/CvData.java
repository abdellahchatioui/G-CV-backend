package com.cvgenerator.model;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

import java.util.List;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class CvData {
    @NotBlank(message = "Le prénom est requis")
    private String prenom;
    
    @NotBlank(message = "Le nom est requis")
    private String nom;
    
    @NotBlank(message = "L'email est requis")
    @Email(message = "Email invalide")
    private String email;
    
    private String telephone;
    private String adresse;
    private String ville;
    private String codePostal;
    private String pays;
    
    private String titreProfessionnel;
    private String resume;
    private String photoBase64; 
    private String permis; 
    private List<String> loisirs;
    
    private List<Experience> experiences;
    private List<Formation> formations;
    private List<String> competences;
    private List<String> langues;


}
