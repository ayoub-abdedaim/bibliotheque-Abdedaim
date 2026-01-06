package org.bibliothequeabdedaim.etudiante6.web;

import org.bibliothequeabdedaim.etudiante6.entities.Etudiant;
import org.bibliothequeabdedaim.etudiante6.repository.EtudiantRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/etudiants")
public class Etudiant6Controller {

    private final EtudiantRepository etudiantRepository;

    public Etudiant6Controller(EtudiantRepository etudiantRepository) {
        this.etudiantRepository = etudiantRepository;
    }


    @GetMapping
    public List<Etudiant> getAllEtudiants() {
        return etudiantRepository.findAll();
    }


    @GetMapping("/{id}")
    public Etudiant getEtudiantById(@PathVariable Long id) {
        return etudiantRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Etudiant not found"));
    }

    @PostMapping
    public Etudiant saveEtudiant(@RequestBody Etudiant etudiant) {
        return etudiantRepository.save(etudiant);
    }

    @PutMapping("/{id}")
    public Etudiant updateEtudiant(
            @PathVariable Long id,
            @RequestBody Etudiant etudiant) {

        Etudiant e = etudiantRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Etudiant not found"));

        e.setNom(etudiant.getNom());
        e.setEmail(etudiant.getEmail());

        return etudiantRepository.save(e);
    }


    @DeleteMapping("/{id}")
    public void deleteEtudiant(@PathVariable Long id) {
        etudiantRepository.deleteById(id);
    }
}
