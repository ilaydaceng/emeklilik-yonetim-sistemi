package com.example.demo.service;

import com.example.demo.entity.SigortaliBilgi;
import com.example.demo.entity.SigortaTur;
import com.example.demo.repository.SigortaliBilgiRepository;
import com.example.demo.repository.SigortaTurRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class SigortaliBilgiService {

    private final SigortaliBilgiRepository sigortaliBilgiRepository;
    private final SigortaTurRepository sigortaTurRepository; // Sigorta türü ilişkisi için

    @Autowired
    public SigortaliBilgiService(SigortaliBilgiRepository sigortaliBilgiRepository, SigortaTurRepository sigortaTurRepository) {
        this.sigortaliBilgiRepository = sigortaliBilgiRepository;
        this.sigortaTurRepository = sigortaTurRepository;
    }

    // Tüm sigortalıları getirir
    public List<SigortaliBilgi> getAllSigortalilar() {
        return sigortaliBilgiRepository.findAll();
    }

    // ID'ye göre sigortalı getirir
    public Optional<SigortaliBilgi> getSigortaliById(Long id) {
        return sigortaliBilgiRepository.findById(id);
    }

    // TC Kimlik Numarasına göre sigortalı getirir
   /* public Optional<SigortaliBilgi> getSigortaliByTcKimlikNo(String tcKimlikNo) {
        return sigortaliBilgiRepository.findByTcKimlikNo(tcKimlikNo);
    }*/

    // Yeni sigortalı kaydeder veya mevcut sigortalıyı günceller
    public Optional<SigortaliBilgi> saveSigortali(SigortaliBilgi sigortaliBilgi) {
        // SigortaTurBilgi'nin varlığını kontrol et ve ilişkilendir
        if (sigortaliBilgi.getSigortaTur() != null && sigortaliBilgi.getSigortaTur().getId() != null) {
            Optional<SigortaTur> existingSigortaTur = sigortaTurRepository.findById(sigortaliBilgi.getSigortaTur().getId());
            if (existingSigortaTur.isPresent()) {
                sigortaliBilgi.setSigortaTur(existingSigortaTur.get());
                return Optional.of(sigortaliBilgiRepository.save(sigortaliBilgi));
            }
        }
        return Optional.empty(); // Geçersiz sigorta türü veya eksik bilgi
    }

    // Sigortalıyı günceller
    public Optional<SigortaliBilgi> updateSigortali(Long id, SigortaliBilgi sigortaliBilgiDetails) {
        return sigortaliBilgiRepository.findById(id).map(existingSigortali -> {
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
                    return null; // Geçersiz sigorta türü ID'si
                }
            } else {
                return null; // Sigorta türü bilgisi eksik
            }
            return sigortaliBilgiRepository.save(existingSigortali);
        });
    }

    // ID'ye göre sigortalıyı siler
    public boolean deleteSigortali(Long id) {
        if (sigortaliBilgiRepository.existsById(id)) {
            sigortaliBilgiRepository.deleteById(id);
            return true;
        }
        return false;
    }
}
