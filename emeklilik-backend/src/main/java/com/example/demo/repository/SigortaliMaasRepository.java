package com.example.demo.repository;

import com.example.demo.entity.SigortaliBilgi;
import com.example.demo.entity.SigortaliMaas;
import lombok.Data;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository

public interface SigortaliMaasRepository extends JpaRepository<SigortaliMaas, Long> {
    // Sigortalı ID, yıl ve aya göre maaş bilgisi bulma
     Optional<SigortaliMaas> findBySigortaliBilgiIdAndYilAndAy(Long sigortaliBilgiId, Integer yil, Integer ay);

    // Bir sigortalıya ait tüm maaş kayıtlarını getirme
    List<SigortaliMaas> findBySigortaliBilgiId(Long sigortaliBilgiId);

}
