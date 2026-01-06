package org.bibliothequeabdedaim.etudiante6.repository;

import org.bibliothequeabdedaim.etudiante6.entities.Etudiant;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EtudiantRepository extends JpaRepository<Etudiant, Long> {
}
