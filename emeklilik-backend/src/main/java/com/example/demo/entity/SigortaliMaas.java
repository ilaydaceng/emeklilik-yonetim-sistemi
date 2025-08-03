package com.example.demo.entity;

import com.vladmihalcea.hibernate.type.json.JsonBinaryType;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDate;
import java.util.Map;

@Entity
@Table(name = "sigortali_maas")
@Data
public class SigortaliMaas {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "emeklilik_baslangic_tarihi")
    private LocalDate emeklilikBaslangicTarihi;

    @Column(name = "tahmini_maas")
    private Double tahminiMaas;

    @Column(name = "yil", nullable = false)
    private Integer yil;

    @Column(name = "ay", nullable = false)
    private Integer ay;

    @Column(name = "maas", nullable = false)
    private Double maas;
/*
    @Type(type = "jsonb")
    @Column(name = "kesintiler", columnDefinition = "jsonb")
    private Map<String, Object> kesintiler;

 */

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "sigortali_id", nullable = false)
    @JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
    private SigortaliBilgi sigortaliBilgi;
}
