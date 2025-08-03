package com.example.demo.entity;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import lombok.Data;

import java.util.List;

@Entity
@Table(name = "sigorta_tur_bilgi")
@Data
public class SigortaTur {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "sigorta_tur_ad", unique = true, nullable = false)
    private String sigortaTurAd;

    @Column(name = "emeklilik_prim_gun")
    private Integer emeklilikPrimGun;

    @Column(name = "emeklilik_yas")
    private Integer emeklilikYas;

    // Bir sigorta türünün birden fazla sigortalı bilgisi olabilir (One-to-Many)
    // mappedBy: SigortaliBilgi sınıfındaki 'sigortaTur' alanı tarafından yönetildiğini belirtir

  @OneToMany(mappedBy = "sigortaTur", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
  @JsonIgnoreProperties("sigortaTur") // Döngüye girmemesi için
    private List<SigortaliBilgi> sigortalilar;

    /*
    // Bir sigorta türünün birden fazla maaş katsayı bilgisi olabilir (One-to-Many)
    @OneToMany(mappedBy = "sigortaTur", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<MaasKatsayiBilgi> maasKatsayilari;

     */
}
