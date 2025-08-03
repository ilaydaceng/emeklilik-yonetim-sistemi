package com.example.demo.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Entity
@Table(name = "users")                                            // PostgreSQL reserved kelimelerden kaçınmak için 'users'
@Data
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "kullanici_ad", unique = true, nullable = false)
    private String kullaniciAd;

    @Column(name = "sifre", nullable = false)
    private String sifre;

    @Column(name = "son_giris_dt")
    private LocalDateTime sonGirisDt;


}
