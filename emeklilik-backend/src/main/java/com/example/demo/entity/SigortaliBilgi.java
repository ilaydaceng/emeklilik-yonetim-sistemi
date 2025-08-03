package com.example.demo.entity;
import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDate;

@Entity
@Table(name = "sigortali_bilgi")
@Data
public class SigortaliBilgi {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "tc_kimlik_no", unique = true, nullable = false, length = 11)
    private String tcKimlikNo;

    @Column(name = "ad", nullable = false)
    private String ad;

    @Column(name = "soyad", nullable = false)
    private String soyad;

    @Column(name = "dogum_dt")
    private LocalDate dogumDt;

    @Column(name = "medeni_durum")
    private String medeniDurum;

    @Column(name = "cinsiyet")
    private String cinsiyet;

    @Column(name = "cocuk_sayisi")
    private Integer cocuk_sayisi;

    // Bir sigortalı bilgisi bir sigorta türüne aittir (Many-to-One)
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "sigorta_tur_id", nullable = false) // Foreign Key
    @com.fasterxml.jackson.annotation.JsonIgnoreProperties({"hibernateLazyInitializer", "handler", "sigortalilar"})
    private SigortaTur sigortaTur;

    // Bir sigortalının birden fazla maaş kaydı olabilir (One-to-Many)
    /*
    @OneToMany(mappedBy = "sigortaliBilgi", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<SigortaliMaas> sigortaliMaaslari;

     */
}