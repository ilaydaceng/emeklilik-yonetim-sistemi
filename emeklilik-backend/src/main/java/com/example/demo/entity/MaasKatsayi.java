package com.example.demo.entity;
import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "maas_katsayi_bilgi")
@Data
public class MaasKatsayi {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "seyyanen", nullable = false)
    private Integer seyyanen;

    @Column(name = "saglik_kesinti", nullable = false)
    private Integer saglik_kesinti;

    @Column(name = "cocuk_parasi", nullable = false)
    private Integer cocuk_parasi;

    @Column(name = "es_yardimi", nullable = false)
    private Integer es_yardimi;

    @Column(name = "maas_katsayi", nullable = false)
    private Double maasKatsayi;

    // Bir maaş katsayısı bilgisi bir sigorta türüne aittir (Many-to-One)
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "sigorta_tur_id", nullable = false) // Foreign Key
    @com.fasterxml.jackson.annotation.JsonIgnoreProperties({"hibernateLazyInitializer", "handler", "sigortalilar"})
    private SigortaTur sigortaTur;
}