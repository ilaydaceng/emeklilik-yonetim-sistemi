package com.example.demo.controller;

import com.example.demo.entity.SigortaTur;
import com.example.demo.repository.SigortaTurRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/sigorta-tur")
@CrossOrigin(origins = "http://localhost:3000", allowCredentials = "true")
public class SigortaTurController {

    @Autowired
    private SigortaTurRepository sigortaTurRepo;

    // Yeni sigorta türü ekleme
    @PostMapping("/ekle")
    public SigortaTur createSigortaTur(@RequestBody SigortaTur sigortaTur) {
        return sigortaTurRepo.save(sigortaTur);
    }

    // Tüm sigorta türlerini listeleme
    @GetMapping
    public List<SigortaTur> getAllSigortaTurleri() {
        return sigortaTurRepo.findAll();
    }

    // ID ile sigorta türü bulma
    @GetMapping("/{id}")
    public Optional<SigortaTur> getSigortaTurById(@PathVariable Long id) {
        return sigortaTurRepo.findById(id);
    }

    // Sigorta türü adına göre arama
    @GetMapping("/ad/{ad}")
    public Optional<SigortaTur> getSigortaTurByAd(@PathVariable String ad) {
        return sigortaTurRepo.findBySigortaTurAd(ad);
    }
    @PutMapping("/{id}")
    public ResponseEntity<SigortaTur> updateSigortaTur(@PathVariable Long id, @RequestBody SigortaTur sigortaTur) {
        Optional<SigortaTur> existing = sigortaTurRepo.findById(id);
        if (existing.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        SigortaTur mevcut = existing.get();
        mevcut.setSigortaTurAd(sigortaTur.getSigortaTurAd());
        mevcut.setEmeklilikPrimGun(sigortaTur.getEmeklilikPrimGun());
        mevcut.setEmeklilikYas(sigortaTur.getEmeklilikYas());

        SigortaTur updated = sigortaTurRepo.save(mevcut);
        return ResponseEntity.ok(updated);
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteSigortaTur(@PathVariable Long id) {
        if (!sigortaTurRepo.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        sigortaTurRepo.deleteById(id);
        return ResponseEntity.noContent().build();  // 204 No Content döner
    }

}
