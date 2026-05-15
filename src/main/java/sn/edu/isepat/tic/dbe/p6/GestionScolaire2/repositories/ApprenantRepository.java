package sn.edu.isepat.tic.dbe.p6.GestionScolaire2.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import sn.edu.isepat.tic.dbe.p6.GestionScolaire2.entities.Apprenant;

@Repository
public interface ApprenantRepository extends JpaRepository<Apprenant, Integer> {
}
