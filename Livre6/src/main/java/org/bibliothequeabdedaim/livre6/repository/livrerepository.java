package org.bibliothequeabdedaim.livre6.repository;

import org.bibliothequeabdedaim.livre6.entities.Livre;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface livrerepository extends JpaRepository<Livre, Long> {

}
