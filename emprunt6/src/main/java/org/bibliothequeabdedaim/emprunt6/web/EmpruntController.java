package org.bibliothequeabdedaim.emprunt6.web;

import org.bibliothequeabdedaim.emprunt6.entities.Emprunt;
import org.bibliothequeabdedaim.emprunt6.repository.EmpruntRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/emprunts")
public class EmpruntController {

    private final EmpruntRepository empruntRepository;

    public EmpruntController(EmpruntRepository empruntRepository) {
        this.empruntRepository = empruntRepository;
    }


    @GetMapping
    public List<Emprunt> getAllEmprunts() {
        return empruntRepository.findAll();
    }


    @GetMapping("/{id}")
    public ResponseEntity<Emprunt> getEmpruntById(@PathVariable Long id) {
        return empruntRepository.findById(id)
                .map(e -> ResponseEntity.ok(e))
                .orElse(ResponseEntity.notFound().build());
    }


    @PostMapping
    public Emprunt saveEmprunt(@RequestBody Emprunt emprunt) {

        if (emprunt.getDateEmprunt() == null) {
            emprunt.setDateEmprunt(LocalDate.now());
        }

        return empruntRepository.save(emprunt);
    }


    @PutMapping("/{id}")
    public ResponseEntity<Emprunt> updateEmprunt(
            @PathVariable Long id,
            @RequestBody Emprunt emprunt) {

        return empruntRepository.findById(id).map(e -> {
            e.setEtudiantId(emprunt.getEtudiantId());
            e.setLivreId(emprunt.getLivreId());
            e.setDateEmprunt(emprunt.getDateEmprunt());
            e.setDateRetour(emprunt.getDateRetour());
            return ResponseEntity.ok(empruntRepository.save(e));
        }).orElse(ResponseEntity.notFound().build());
    }


    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteEmprunt(@PathVariable Long id) {

        if (!empruntRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }

        empruntRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
