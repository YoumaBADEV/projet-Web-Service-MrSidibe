package sn.edu.isepat.tic.dbe.p6.GestionScolaire2.dto;

import lombok.*;
import sn.edu.isepat.tic.dbe.p6.GestionScolaire2.entities.Genre;

import java.time.LocalDate;
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class InscriptionRequestDto {
    private String prenom;
    private String nom;
    private Boolean etranger;
    private Genre genre;
    private String adresse;
    private String telephone;
    private Integer promo;
    private LocalDate dateInscription;
    private double montant;
    private String adresseRecupBus;
    private String email;
}
