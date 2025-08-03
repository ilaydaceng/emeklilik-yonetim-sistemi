package com.example.demo.controller;

import com.example.demo.entity.MaasKatsayi;
import com.example.demo.service.MaasKatsayiBilgiService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/maas-katsayi")
@CrossOrigin(origins = "http://localhost:3000")
public class MaasKatsayiController {

    @Autowired
    private MaasKatsayiBilgiService maasKatsayiBilgiService;


    // 🔹 Tüm maaş katsayılarını getir
    @GetMapping
    public List<MaasKatsayi> getAllMaasKatsayilari() {
        return maasKatsayiBilgiService.getAllMaasKatsayilari();
    }

    // 🔹 Sigorta türüne göre maaş katsayılarını getir
    @GetMapping("/sigorta-tur/{adi}")
    public List<MaasKatsayi> getBySigortaTurAdi(@PathVariable String adi) {
        return maasKatsayiBilgiService.getBySigortaTurAdi(adi);
    }

    // 🔹 ID'ye göre getir
    @GetMapping("/{id}")
    public ResponseEntity<MaasKatsayi> getById(@PathVariable Long id) {
        Optional<MaasKatsayi> maasKatsayi = maasKatsayiBilgiService.getMaasKatsayiById(id);
        return maasKatsayi.map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // 🔹 Yeni maaş katsayısı oluştur
    @PostMapping("/ekle")
    public ResponseEntity<MaasKatsayi> createMaasKatsayi(@RequestBody MaasKatsayi maasKatsayi) {
        Optional<MaasKatsayi> created = maasKatsayiBilgiService.saveMaasKatsayi(maasKatsayi);
        return created.map(value -> new ResponseEntity<>(value, HttpStatus.CREATED))
                .orElse(new ResponseEntity<>(HttpStatus.BAD_REQUEST));
    }

    // 🔹 Maaş katsayısını güncelle
    @PutMapping("/{id}")
    public ResponseEntity<MaasKatsayi> updateMaasKatsayi(@PathVariable Long id, @RequestBody MaasKatsayi maasKatsayi) {
        Optional<MaasKatsayi> updated = maasKatsayiBilgiService.updateMaasKatsayi(id, maasKatsayi);
        return updated.map(ResponseEntity::ok)
                .orElse(new ResponseEntity<>(HttpStatus.BAD_REQUEST));
    }

    // 🔹 Maaş katsayısını sil
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteMaasKatsayi(@PathVariable Long id) {
        boolean deleted = maasKatsayiBilgiService.deleteMaasKatsayi(id);
        return deleted ? ResponseEntity.noContent().build() : ResponseEntity.notFound().build();
    }
}
