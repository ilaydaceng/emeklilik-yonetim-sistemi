package com.example.demo.controller;

import com.example.demo.dto.MaasBilgiDTO;
import com.example.demo.service.SigortaliMaasService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/sigortali-maas")
@CrossOrigin(origins = "http://localhost:3000")
public class SigortaliMaasController {

    @Autowired
    private SigortaliMaasService sigortaliMaasService;

    @GetMapping("/adsoyad")
    public MaasBilgiDTO maasBilgisiGetir(@RequestParam String ad, @RequestParam String soyad) {
        return sigortaliMaasService.hesaplaMaasAdSoyadIle(ad, soyad);
    }
    @GetMapping("/tcKimlikNo/{tcKimlikNo}")
    public MaasBilgiDTO maasBilgisiGetir(@PathVariable String tcKimlikNo) {
        return sigortaliMaasService.hesaplaMaastcKimlikNoIle(tcKimlikNo);
    }




}
