package com.example.demo.controller;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/menus")
@CrossOrigin(origins = "http://localhost:3000")
public class MenuController {

    @GetMapping("/tables")
    public List<String> getTables() {
        // Menüde gösterilecek tablo isimleri hard-coded
        return List.of("sigortali_bilgi", "sigorta_tur_bilgi", "maas_katsayi_bilgi");
    }
}
