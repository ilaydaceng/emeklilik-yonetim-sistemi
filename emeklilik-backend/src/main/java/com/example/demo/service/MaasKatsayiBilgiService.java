package com.example.demo.service;

import com.example.demo.entity.MaasKatsayi;
import com.example.demo.entity.SigortaTur;
import com.example.demo.repository.MaasKatsayiBilgiRepository;
import com.example.demo.repository.SigortaTurRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class MaasKatsayiBilgiService {

    private final MaasKatsayiBilgiRepository maasKatsayiBilgiRepository;
    private final SigortaTurRepository sigortaTurRepository; // Sigorta türü ilişkisi için
    private List<MaasKatsayi> all;

    @Autowired
    public MaasKatsayiBilgiService(MaasKatsayiBilgiRepository maasKatsayiBilgiRepository, SigortaTurRepository sigortaTurRepository) {
        this.maasKatsayiBilgiRepository = maasKatsayiBilgiRepository;
        this.sigortaTurRepository = sigortaTurRepository;
    }

    public List<MaasKatsayi> getAllMaasKatsayilari() {
        return maasKatsayiBilgiRepository.findAll();
    }
    public Optional<MaasKatsayi> getMaasKatsayiById(Long id) {
        return maasKatsayiBilgiRepository.findById(id);
    }
    public List<MaasKatsayi> getBySigortaTurAdi(String adi) {
        return maasKatsayiBilgiRepository.findBySigortaTur_SigortaTurAd(adi);
    }

   /* public Optional<MaasKatsayi> saveMaasKatsayi(MaasKatsayi maasKatsayi) {
        return Optional.of(maasKatsayiBilgiRepository.save(maasKatsayi));
    }*/


    // Yeni maaş katsayısı kaydeder veya mevcut maaş katsayısını günceller
    public Optional<MaasKatsayi> saveMaasKatsayi(MaasKatsayi maasKatsayi) {
        // SigortaTurBilgi'nin varlığını kontrol et ve ilişkilendir
        if (maasKatsayi.getSigortaTur() != null && maasKatsayi.getSigortaTur().getId() != null) {
            Optional<SigortaTur> existingSigortaTur = sigortaTurRepository.findById(maasKatsayi.getSigortaTur().getId());
            if (existingSigortaTur.isPresent()) {
                maasKatsayi.setSigortaTur(existingSigortaTur.get());
                return Optional.of(maasKatsayiBilgiRepository.save(maasKatsayi));
            }
        }
        return Optional.empty(); // Geçersiz sigorta türü veya eksik bilgi
    }

    // Maaş katsayısını günceller
    public Optional<MaasKatsayi> updateMaasKatsayi(Long id, MaasKatsayi maasKatsayiDetails) {
        return maasKatsayiBilgiRepository.findById(id).map(existingMaasKatsayi -> {

            existingMaasKatsayi.setSeyyanen(maasKatsayiDetails.getSeyyanen());
            existingMaasKatsayi.setSaglik_kesinti(maasKatsayiDetails.getSaglik_kesinti());
            existingMaasKatsayi.setCocuk_parasi(maasKatsayiDetails.getCocuk_parasi());
            existingMaasKatsayi.setEs_yardimi(maasKatsayiDetails.getEs_yardimi());
            existingMaasKatsayi.setMaasKatsayi(maasKatsayiDetails.getMaasKatsayi());

            // SigortaTürü güncelleme
            if (maasKatsayiDetails.getSigortaTur() != null && maasKatsayiDetails.getSigortaTur().getId() != null) {
                Optional<SigortaTur> existingSigortaTur = sigortaTurRepository.findById(maasKatsayiDetails.getSigortaTur().getId());
                existingSigortaTur.ifPresent(existingMaasKatsayi::setSigortaTur);
            }

            return maasKatsayiBilgiRepository.save(existingMaasKatsayi);
        });
    }


    // ID'ye göre maaş katsayısını siler
    public boolean deleteMaasKatsayi(Long id) {
        if (maasKatsayiBilgiRepository.existsById(id)) {
            maasKatsayiBilgiRepository.deleteById(id);
            return true;
        }
        return false;
    }
}





