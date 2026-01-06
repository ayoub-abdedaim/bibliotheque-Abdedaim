package org.bibliothequeabdedaim.livre6.web;

import org.bibliothequeabdedaim.livre6.entities.Livre;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Collection;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@RestController
@RequestMapping("/api/livres")
public class LivreController {


    private final ConcurrentHashMap<Long, Livre> store = new ConcurrentHashMap<>();
    private final AtomicLong idGen = new AtomicLong(0);


    @GetMapping
    public Collection<Livre> all() {
        return store.values();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Livre> get(@PathVariable Long id) {
        Livre livre = store.get(id);
        if (livre == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(livre);
    }


    @PostMapping
    public ResponseEntity<Livre> create(@RequestBody Livre livre) {
        long id = idGen.incrementAndGet();
        livre.setIdLivre(id);
        store.put(id, livre);
        return ResponseEntity.ok(livre);
    }


    @PutMapping("/{id}")
    public ResponseEntity<Livre> update(
            @PathVariable Long id,
            @RequestBody Livre livre) {

        if (!store.containsKey(id)) {
            return ResponseEntity.notFound().build();
        }
        livre.setIdLivre(id);
        store.put(id, livre);
        return ResponseEntity.ok(livre);
    }


    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        if (store.remove(id) == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.noContent().build();
    }
}
