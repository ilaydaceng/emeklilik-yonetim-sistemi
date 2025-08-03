package com.example.demo.repository;

import com.example.demo.entity.SigortaTur;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;


@Repository
public interface SigortaTurRepository extends JpaRepository<SigortaTur, Long> {
    Optional<SigortaTur> findBySigortaTurAd(String sigortaTurAd);

    // Sigorta türü adına göre sigorta türü bulma metodu
// Opsiyonel: Bir SigortaTurBilgi'ye bağlı kaç MaasKatsayiBilgi var saymak için
   /* default long countByMaasKatsayilari_SigortaTur_Id(Long sigortaTurId) {
        return 0;
    }*/
}