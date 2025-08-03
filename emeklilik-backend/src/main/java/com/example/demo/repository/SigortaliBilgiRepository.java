package com.example.demo.repository;

import com.example.demo.entity.SigortaTur;
import com.example.demo.entity.SigortaliBilgi;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface SigortaliBilgiRepository extends JpaRepository<SigortaliBilgi, Long> {

    List<SigortaliBilgi> findBySigortaTur(SigortaTur sigortaTur);
    Optional<SigortaliBilgi> findByAdAndSoyad(String ad, String soyad);
    Optional<SigortaliBilgi> findByTcKimlikNo(String tcKimlikNo);



    List<SigortaliBilgi> findBySigortaTur_SigortaTurAdIgnoreCase(String ad);
    // TC Kimlik Numarasına göre sigortalı bilgisi bulma metodu
    //Optional<SigortaliBilgi> findByTcKimlikNo(String tcKimlikNo);

}