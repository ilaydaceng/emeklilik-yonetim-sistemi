package com.example.demo.controller;

import com.example.demo.entity.SigortaliBilgi;
import com.example.demo.repository.SigortaliBilgiRepository;
import com.example.demo.repository.SigortaTurRepository;
import com.example.demo.entity.SigortaTur;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/sigortalilar")
@CrossOrigin(origins = "http://localhost:3000") // React uygulamanızın çalıştığı portu buraya yazın
public class SigortaliBilgiController {

    @Autowired
    private SigortaliBilgiRepository sigortaliBilgiRepository;

    @Autowired
    private SigortaTurRepository sigortaTurRepository;

    // Tüm sigortalıları getir
    @GetMapping
    public List<SigortaliBilgi> getAllSigortalilar() {
        return sigortaliBilgiRepository.findAll();
    }

    // ID'ye göre sigortalı getir
    @GetMapping("/{id}")
    public ResponseEntity<SigortaliBilgi> getSigortaliById(@PathVariable Long id) {
        Optional<SigortaliBilgi> sigortali = sigortaliBilgiRepository.findById(id);
        return sigortali.map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    // Sigorta türüne göre sigortalıları getir
    @GetMapping("/tur/{turAd}")
    public ResponseEntity<List<SigortaliBilgi>> getSigortalilarBySigortaTurAd(@PathVariable String turAd) {
        Optional<SigortaTur> sigortaTur = sigortaTurRepository.findBySigortaTurAd(turAd);
        if (sigortaTur.isPresent()) {
            List<SigortaliBilgi> liste = sigortaliBilgiRepository.findBySigortaTur(sigortaTur.get());
            return ResponseEntity.ok(liste);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    // Yeni sigortalı oluştur
    @PostMapping("/ekle")
    public ResponseEntity<SigortaliBilgi> createSigortali(@RequestBody SigortaliBilgi sigortaliBilgi) {
        // SigortaTurBilgi'nin varlığını kontrol et ve ilişkilendir
        if (sigortaliBilgi.getSigortaTur() != null && sigortaliBilgi.getSigortaTur().getId() != null) {
            Optional<SigortaTur> existingSigortaTur = sigortaTurRepository.findById(sigortaliBilgi.getSigortaTur().getId());
            if (existingSigortaTur.isPresent()) {
                sigortaliBilgi.setSigortaTur(existingSigortaTur.get());
            } else {
                return ResponseEntity.badRequest().body(null); // Geçersiz sigorta türü ID'si
            }
        } else {
            return ResponseEntity.badRequest().body(null); // Sigorta türü bilgisi eksik
        }
        SigortaliBilgi savedSigortali = sigortaliBilgiRepository.save(sigortaliBilgi);
        return new ResponseEntity<>(savedSigortali, HttpStatus.CREATED);
    }

    // Sigortalıyı güncelle
    @PutMapping("/{id}")
    public ResponseEntity<SigortaliBilgi> updateSigortali(@PathVariable Long id, @RequestBody SigortaliBilgi sigortaliBilgiDetails) {
        Optional<SigortaliBilgi> sigortali = sigortaliBilgiRepository.findById(id);
        if (sigortali.isPresent()) {
            SigortaliBilgi existingSigortali = sigortali.get();
            existingSigortali.setTcKimlikNo(sigortaliBilgiDetails.getTcKimlikNo());
            existingSigortali.setAd(sigortaliBilgiDetails.getAd());
            existingSigortali.setSoyad(sigortaliBilgiDetails.getSoyad());
            existingSigortali.setDogumDt(sigortaliBilgiDetails.getDogumDt());
            existingSigortali.setMedeniDurum(sigortaliBilgiDetails.getMedeniDurum());
            existingSigortali.setCinsiyet(sigortaliBilgiDetails.getCinsiyet());

            // SigortaTurBilgi'yi güncelle
            if (sigortaliBilgiDetails.getSigortaTur() != null && sigortaliBilgiDetails.getSigortaTur().getId() != null) {
                Optional<SigortaTur> existingSigortaTur = sigortaTurRepository.findById(sigortaliBilgiDetails.getSigortaTur().getId());
                if (existingSigortaTur.isPresent()) {
                    existingSigortali.setSigortaTur(existingSigortaTur.get());
                } else {
                    return ResponseEntity.badRequest().body(null); // Geçersiz sigorta türü ID'si
                }
            } else {
                return ResponseEntity.badRequest().body(null); // Sigorta türü bilgisi eksik
            }

            SigortaliBilgi updatedSigortali = sigortaliBilgiRepository.save(existingSigortali);
            return ResponseEntity.ok(updatedSigortali);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    // Sigortalıyı sil
    @DeleteMapping("/{id}")
    public ResponseEntity<HttpStatus> deleteSigortali(@PathVariable Long id) {
        try {
            sigortaliBilgiRepository.deleteById(id);
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}
