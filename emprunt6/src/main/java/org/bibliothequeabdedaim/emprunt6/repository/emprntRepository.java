package org.bibliothequeabdedaim.emprunt6.repository;

import org.bibliothequeabdedaim.emprunt6.entities.Emprunt;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


@Repository
public interface emprntRepository extends JpaRepository<Emprunt, Long> {

}


