package com.example.demo.repository;

import com.example.demo.entity.MaasKatsayi;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface MaasKatsayiBilgiRepository extends JpaRepository<MaasKatsayi, Long> {
    // Yıla ve sigorta türüne göre maaş katsayısı bulma
    Optional<MaasKatsayi> findBySigortaTurId(Long sigortaTurId);
    // Opsiyonel: SigortaTur'un adına göre MaaşKatsayiBilgi listesini döndürmek için (daha sonra servis katmanında kullanılabilir)
    List<MaasKatsayi> findBySigortaTur_SigortaTurAdContainingIgnoreCase(String sigortaTurAd);
    List<MaasKatsayi> findBySigortaTur_SigortaTurAd(String sigortaTurAd);


}