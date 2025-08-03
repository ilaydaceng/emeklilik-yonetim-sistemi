package com.example.demo.service;

import com.example.demo.dto.MaasBilgiDTO;
import com.example.demo.entity.MaasKatsayi;
import com.example.demo.entity.SigortaliBilgi;
import com.example.demo.entity.SigortaliMaas;
import com.example.demo.repository.MaasKatsayiBilgiRepository;
import com.example.demo.repository.SigortaliBilgiRepository;
import com.example.demo.repository.SigortaliMaasRepository;
import lombok.Data;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.Period;


@Service
@Data
public class SigortaliMaasService {

    @Autowired
    private SigortaliBilgiRepository sigortaliBilgiRepository;

    @Autowired
    private SigortaliMaasRepository sigortaliMaasRepository;

    @Autowired
    private MaasKatsayiBilgiRepository maasKatsayiBilgiRepository;

    public MaasBilgiDTO hesaplaMaasAdSoyadIle(String ad, String soyad) {
        SigortaliBilgi sigortali = sigortaliBilgiRepository.findByAdAndSoyad(ad, soyad)
                .orElseThrow(() -> new RuntimeException("Sigortalı bulunamadı."));

        return hesaplaMaas(sigortali);
    }

    public MaasBilgiDTO hesaplaMaastcKimlikNoIle(String tcKimlikNo) {
        SigortaliBilgi sigortali = sigortaliBilgiRepository.findByTcKimlikNo(tcKimlikNo)
                .orElseThrow(() -> new RuntimeException("Sigortalı bulunamadı."));

        return hesaplaMaas(sigortali);
    }

    // Ortak maaş hesaplama logic'i
    private MaasBilgiDTO hesaplaMaas(SigortaliBilgi sigortali) {
        int yas = Period.between(sigortali.getDogumDt(), LocalDate.now()).getYears();
        int emeklilikYas = sigortali.getSigortaTur().getEmeklilikYas();
        boolean emekliMi = yas >= emeklilikYas;
        LocalDate emeklilikTarihi = sigortali.getDogumDt().plusYears(emeklilikYas);

        MaasKatsayi katsayi = maasKatsayiBilgiRepository.findBySigortaTurId(sigortali.getSigortaTur().getId())
                .orElseThrow(() -> new RuntimeException("Maaş katsayısı bilgisi bulunamadı."));

        int cocukParasi = sigortali.getCocuk_sayisi() * katsayi.getCocuk_parasi();
        int esYardimi = sigortali.getMedeniDurum().equalsIgnoreCase("Evli") ? katsayi.getEs_yardimi() : 0;

        double netMaas = (katsayi.getSeyyanen() + cocukParasi + esYardimi - katsayi.getSaglik_kesinti()) * katsayi.getMaasKatsayi();

        MaasBilgiDTO dto = new MaasBilgiDTO();
        dto.setTcKimlikNo(sigortali.getTcKimlikNo());
        dto.setAd(sigortali.getAd());
        dto.setSoyad(sigortali.getSoyad());
        dto.setYas(yas);
        dto.setEmekliMi(emekliMi);
        dto.setEmeklilikBaslangicTarihi(emeklilikTarihi);
        dto.setTahminiMaas(emekliMi ? netMaas : 0);

        if (emekliMi) {
            SigortaliMaas maas = new SigortaliMaas();
            maas.setSigortaliBilgi(sigortali);
            maas.setEmeklilikBaslangicTarihi(emeklilikTarihi);
            maas.setTahminiMaas(netMaas);
            maas.setYil(LocalDate.now().getYear());
            maas.setAy(LocalDate.now().getMonthValue());
            maas.setMaas(netMaas);

            sigortaliMaasRepository.save(maas);
        }

        return dto;
    }


}
