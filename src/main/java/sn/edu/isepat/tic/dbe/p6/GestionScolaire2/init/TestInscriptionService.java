package sn.edu.isepat.tic.dbe.p6.GestionScolaire2.init;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.logging.Log;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;
import sn.edu.isepat.tic.dbe.p6.GestionScolaire2.dto.InscriptionRequestDto;
import sn.edu.isepat.tic.dbe.p6.GestionScolaire2.entities.Genre;
import sn.edu.isepat.tic.dbe.p6.GestionScolaire2.service.InscriptionService;

import java.time.LocalDate;

@Slf4j
@RequiredArgsConstructor
@Component
@Service
public class TestInscriptionService implements CommandLineRunner {
    private final InscriptionService inscriptionService;
    @Override
    public void run(String... args) throws Exception {
        log.info("Test Inscription service demarre");
        InscriptionRequestDto inscriptionNabou = InscriptionRequestDto.builder()
                .nom("sow")
                .prenom("seynabou")
                .etranger(false)
                .genre(Genre.FEMININ)
                .dateInscription(LocalDate.of(1997, 12, 22))
                .adresse("kaolack")
                .email("nb@sow.com")
                .telephone("783334566")
                .promo(6)

                .build();
        InsciptionService.inscrire(inscriptionNabou);
    log.info("Le test est termine");

    }

    public InscriptionService getServiceInscription() {
        return serviceInscription;
    }
}
