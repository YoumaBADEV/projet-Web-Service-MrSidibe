package sn.edu.isepat.tic.dbe.p6.GestionScolaire2.service;

import sn.edu.isepat.tic.dbe.p6.GestionScolaire2.dto.InscriptionRequestDto;
import sn.edu.isepat.tic.dbe.p6.GestionScolaire2.entities.Apprenant;
import sn.edu.isepat.tic.dbe.p6.GestionScolaire2.repositories.ApprenantRepository;

public class InscriptionService {
    private final ApprenantRepository apprenantRepository;
    public InscriptionService(ApprenantRepository apprenantRepository){
        this.apprenantRepository = apprenantRepository;

    }

    public void inscrire(InscriptionRequestDto inscription){
        Apprenant apprenant = Apprenant.builder()
                .prenom(inscription.getPrenom())
                .nom(inscription.getNom())
                .adresse(inscription.getAdresse())
                .email(inscription.getEmail())
                .telephone(inscription.getTelephone())
                .genre(inscription.getGenre())
                .promo(inscription.getPromo())
                .etranger(inscription.getEtranger())
                .build();
        apprenantRepository.save(apprenant);

    }
}
