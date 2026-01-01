package com.example.Voiture.controllers;

import com.example.Voiture.entities.Voiture;
import com.example.Voiture.models.Client;
import com.example.Voiture.repositories.VoitureRepository;
import com.example.Voiture.services.ClientService;
import com.example.Voiture.services.VoitureService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

/**
 * Contrôleur REST pour les voitures
 */
@RestController
public class VoitureController {
    @Autowired
    private VoitureRepository voitureRepository;
    @Autowired
    private VoitureService voitureService;
    @Autowired
    private ClientService clientService;

    @GetMapping(value = "/voitures", produces = { "application/json" })
    public ResponseEntity<Object> findAll() {
        try {
            List<Voiture> voitures = voitureRepository.findAll();
            voitures.forEach(v -> {
                try {
                    v.setClient(clientService.clientById(v.getIdClient()));
                } catch (Exception e) {
                }
            });
            return ResponseEntity.ok(voitures);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Erreur");
        }
    }

    @GetMapping("/voitures/{id}")
    public ResponseEntity<Object> findById(@PathVariable Long id) {
        try {
            Voiture v = voitureRepository.findById(id).orElseThrow(() -> new Exception("Non trouvé"));
            v.setClient(clientService.clientById(v.getIdClient()));
            return ResponseEntity.ok(v);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Non trouvé");
        }
    }

    @GetMapping("/voitures/client/{id}")
    public ResponseEntity<Object> findByClient(@PathVariable Long id) {
        try {
            Client c = clientService.clientById(id);
            if (c != null) {
                List<Voiture> voitures = voitureRepository.findByIdClient(id);
                voitures.forEach(v -> v.setClient(c));
                return ResponseEntity.ok(voitures);
            }
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Non trouvé");
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Erreur");
        }
    }

    @PostMapping("/voitures/{clientId}")
    public ResponseEntity<Object> save(@PathVariable Long clientId, @RequestBody Voiture voiture) {
        try {
            Client c = clientService.clientById(clientId);
            if (c != null) {
                voiture.setClient(c);
                voiture.setIdClient(clientId);
                return ResponseEntity.ok(voitureService.enregistrerVoiture(voiture));
            }
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Non trouvé");
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Erreur");
        }
    }

    @PutMapping("/voitures/{id}")
    public ResponseEntity<Object> update(@PathVariable Long id, @RequestBody Voiture updated) {
        try {
            Voiture existing = voitureRepository.findById(id).orElseThrow(() -> new Exception("Non trouvé"));
            if (updated.getMatricule() != null)
                existing.setMatricule(updated.getMatricule());
            if (updated.getMarque() != null)
                existing.setMarque(updated.getMarque());
            if (updated.getModel() != null)
                existing.setModel(updated.getModel());
            return ResponseEntity.ok(voitureRepository.save(existing));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Erreur");
        }
    }

    @GetMapping("/voitures/init")
    public ResponseEntity<Object> initData() {
        try {
            Client c1 = clientService.clientById(2L);
            Client c2 = clientService.clientById(1L);
            voitureRepository.save(new Voiture(null, "Toyota", "A 25 333", "Corolla", 1L, c2));
            voitureRepository.save(new Voiture(null, "Renault", "B 6 3456", "Megane", 1L, c2));
            voitureRepository.save(new Voiture(null, "Peugeot", "A 55 4444", "301", 2L, c1));
            return ResponseEntity.ok("Données initialisées");
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Erreur");
        }
    }
}
