package sn.edu.isepat.tic.dbe.p6.GestionScolaire2.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
@Getter
@Setter
@Entity(name = "inscription")
public class Inscription {
    @Id
    private Integer id;

    @Column(nullable = false)
    protected LocalDate dateInscription;
    private String adresseRecupBus;

    private  Double montant ;

    @JoinColumn(nullable = false)
    @ManyToOne
    private Apprenant apprenant;
}
