package sn.edu.isepat.tic.dbe.p6.GestionScolaire2.entities;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Apprenant {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(length = 50, nullable = false)
    private String nom;
    private String email;

    @Column(length = 100, nullable = false)
    private String prenom;

    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private Genre genre;

    @Column(nullable = false)
    private Boolean etranger;

    @Column(nullable = false)
    private int promo;

    private String adresse;
    private String telephone;
}
