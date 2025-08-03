package com.example.demo.service;

import com.example.demo.entity.SigortaTur;
import com.example.demo.repository.SigortaTurRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class SigortaTurService {

    private final SigortaTurRepository sigortaTurRepository;

    @Autowired
    public SigortaTurService(SigortaTurRepository sigortaTurRepository) {
        this.sigortaTurRepository = sigortaTurRepository;
    }

    // Tüm sigorta türlerini getirir
    public List<SigortaTur> getAllSigortaTurleri() {
        return sigortaTurRepository.findAll();
    }

    // ID'ye göre sigorta türü getirir
    public Optional<SigortaTur> getSigortaTurById(Long id) {
        return sigortaTurRepository.findById(id);
    }

    // Sigorta türü adına göre sigorta türü getirir
    public Optional<SigortaTur> getSigortaTurByAd(String sigortaTurAd) {
        return sigortaTurRepository.findBySigortaTurAd(sigortaTurAd);
    }

    // Yeni sigorta türü kaydeder veya mevcut sigorta türünü günceller
    public SigortaTur saveSigortaTur(SigortaTur sigortaTur) {
        return sigortaTurRepository.save(sigortaTur);
    }

    // Sigorta türünü günceller
    public Optional<SigortaTur> updateSigortaTur(Long id, SigortaTur sigortaTurDetails) {
        return sigortaTurRepository.findById(id).map(existingSigortaTur -> {
            existingSigortaTur.setSigortaTurAd(sigortaTurDetails.getSigortaTurAd());
            existingSigortaTur.setEmeklilikPrimGun(sigortaTurDetails.getEmeklilikPrimGun());
            existingSigortaTur.setEmeklilikYas(sigortaTurDetails.getEmeklilikYas());
            // İlişkili listeleri doğrudan burada güncellemek yerine, ilgili servisler aracılığıyla yönetmek daha iyidir.
            // existingSigortaTur.setSigortalilar(sigortaTurDetails.getSigortalilar());
            // existingSigortaTur.setMaasKatsayilari(sigortaTurDetails.getMaasKatsayilari());
            return sigortaTurRepository.save(existingSigortaTur);
        });
    }

    // ID'ye göre sigorta türünü siler
    public boolean deleteSigortaTur(Long id) {
        if (sigortaTurRepository.existsById(id)) {
            sigortaTurRepository.deleteById(id);
            return true;
        }
        return false;
    }
}
