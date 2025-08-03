package com.example.demo.dto;
import lombok.Data;
import java.time.LocalDate;

@Data
public class MaasBilgiDTO {
    private String tcKimlikNo;
    private String ad;
    private String soyad;
    private int yas;
    private boolean emekliMi;
    private LocalDate emeklilikBaslangicTarihi;
    private double tahminiMaas;
}
